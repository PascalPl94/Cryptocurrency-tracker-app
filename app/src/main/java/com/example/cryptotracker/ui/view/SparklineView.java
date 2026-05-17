package com.example.cryptotracker.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.example.cryptotracker.R;
import com.example.cryptotracker.data.local.entity.PricePointEntity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SparklineView extends View {
    private final Paint linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint baselinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path linePath = new Path();
    private final Path fillPath = new Path();
    private List<Double> prices = Collections.emptyList();
    private double changePercent = 0.0;

    public SparklineView(Context context) {
        super(context);
        init();
    }

    public SparklineView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public SparklineView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeWidth(getResources().getDisplayMetrics().density * 2.2f);
        linePaint.setStrokeCap(Paint.Cap.ROUND);
        linePaint.setStrokeJoin(Paint.Join.ROUND);

        fillPaint.setStyle(Paint.Style.FILL);

        baselinePaint.setStyle(Paint.Style.STROKE);
        baselinePaint.setStrokeWidth(getResources().getDisplayMetrics().density);
        baselinePaint.setColor(ContextCompat.getColor(getContext(), R.color.sparkline_neutral));
        baselinePaint.setAlpha(70);
    }

    public void setPrices(List<Double> prices) {
        this.prices = prices == null ? Collections.emptyList() : new ArrayList<>(prices);
        invalidate();
    }

    public void setPricePoints(List<PricePointEntity> points) {
        List<Double> next = new ArrayList<>();
        if (points != null) {
            for (PricePointEntity point : points) {
                next.add(point.price);
            }
        }
        setPrices(next);
    }

    public void setChangePercent(double changePercent) {
        this.changePercent = changePercent;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() - getPaddingLeft() - getPaddingRight();
        int height = getHeight() - getPaddingTop() - getPaddingBottom();
        if (width <= 0 || height <= 0) {
            return;
        }
        int color = changePercent >= 0
                ? ContextCompat.getColor(getContext(), R.color.gain)
                : ContextCompat.getColor(getContext(), R.color.loss);
        linePaint.setColor(color);
        fillPaint.setColor(color);
        fillPaint.setAlpha(28);

        float left = getPaddingLeft();
        float top = getPaddingTop();
        float bottom = top + height;
        canvas.drawLine(left, top + height / 2f, left + width, top + height / 2f, baselinePaint);

        if (prices.size() < 2) {
            return;
        }

        double min = Double.MAX_VALUE;
        double max = -Double.MAX_VALUE;
        for (double price : prices) {
            if (Double.isNaN(price) || Double.isInfinite(price)) {
                continue;
            }
            min = Math.min(min, price);
            max = Math.max(max, price);
        }
        if (min == Double.MAX_VALUE || max == -Double.MAX_VALUE) {
            return;
        }
        double range = Math.max(0.0000001, max - min);

        linePath.reset();
        fillPath.reset();
        for (int i = 0; i < prices.size(); i++) {
            float x = left + (width * i / (float) (prices.size() - 1));
            float y = bottom - (float) ((prices.get(i) - min) / range * height);
            if (i == 0) {
                linePath.moveTo(x, y);
                fillPath.moveTo(x, bottom);
                fillPath.lineTo(x, y);
            } else {
                linePath.lineTo(x, y);
                fillPath.lineTo(x, y);
            }
        }
        fillPath.lineTo(left + width, bottom);
        fillPath.close();
        canvas.drawPath(fillPath, fillPaint);
        canvas.drawPath(linePath, linePaint);
    }
}
