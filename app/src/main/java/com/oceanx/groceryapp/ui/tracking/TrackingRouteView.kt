package com.oceanx.groceryapp.ui.tracking

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.core.content.ContextCompat
import com.oceanx.groceryapp.R

class TrackingRouteView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val routePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.tracking_route)
        strokeWidth = 6f
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
        pathEffect = CornerPathEffect(40f)
    }

    private val routeBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.tracking_route_bg)
        strokeWidth = 14f
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
        pathEffect = CornerPathEffect(40f)
    }

    private val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.primary)
    }

    private val dotBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.card_background)
    }

    private val storePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.accent)
    }

    private val homePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.success)
    }

    private val gridPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.divider)
        strokeWidth = 1f
        style = Paint.Style.STROKE
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.text_hint)
        textSize = 24f
        textAlign = Paint.Align.CENTER
    }

    private val routePath = Path()
    private val animatedPath = Path()
    private val pathMeasure = PathMeasure()

    private var progress = 0f
    private var pathLength = 0f
    private var driverX = 0f
    private var driverY = 0f

    private var animator: ValueAnimator? = null

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        buildRoute(w.toFloat(), h.toFloat())
    }

    private fun buildRoute(w: Float, h: Float) {
        routePath.reset()
        val padX = w * 0.12f
        val padY = h * 0.15f

        // Create a winding route from store (top-left) to home (bottom-right)
        routePath.moveTo(padX, padY)
        routePath.cubicTo(
            w * 0.35f, padY,
            w * 0.25f, h * 0.45f,
            w * 0.5f, h * 0.4f
        )
        routePath.cubicTo(
            w * 0.75f, h * 0.35f,
            w * 0.65f, h * 0.65f,
            w * 0.85f, h * 0.55f
        )
        routePath.cubicTo(
            w * 0.95f, h * 0.5f,
            w * 0.9f, h * 0.75f,
            w - padX, h - padY
        )

        pathMeasure.setPath(routePath, false)
        pathLength = pathMeasure.length
    }

    fun setProgress(p: Float) {
        progress = p.coerceIn(0f, 100f) / 100f
        updateDriverPosition()
        invalidate()
    }

    private fun updateDriverPosition() {
        if (pathLength <= 0) return
        val pos = FloatArray(2)
        pathMeasure.getPosTan(pathLength * progress, pos, null)
        driverX = pos[0]
        driverY = pos[1]

        // Build animated path up to current progress
        animatedPath.reset()
        pathMeasure.getSegment(0f, pathLength * progress, animatedPath, true)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        val padX = w * 0.12f
        val padY = h * 0.15f

        // Draw subtle grid
        val gridSpacing = 40f
        var x = 0f
        while (x < w) {
            canvas.drawLine(x, 0f, x, h, gridPaint)
            x += gridSpacing
        }
        var y = 0f
        while (y < h) {
            canvas.drawLine(0f, y, w, y, gridPaint)
            y += gridSpacing
        }

        // Draw full route background
        canvas.drawPath(routePath, routeBgPaint)

        // Draw animated progress route
        if (progress > 0) {
            canvas.drawPath(animatedPath, routePaint)
        }

        // Draw store marker
        canvas.drawCircle(padX, padY, 16f, dotBgPaint)
        canvas.drawCircle(padX, padY, 12f, storePaint)
        canvas.drawText("🏪", padX, padY - 24f, textPaint)

        // Draw home marker
        canvas.drawCircle(w - padX, h - padY, 16f, dotBgPaint)
        canvas.drawCircle(w - padX, h - padY, 12f, homePaint)
        canvas.drawText("🏠", w - padX, h - padY - 24f, textPaint)

        // Draw driver dot (animated)
        if (progress > 0 && driverX > 0) {
            canvas.drawCircle(driverX, driverY, 20f, dotBgPaint)
            canvas.drawCircle(driverX, driverY, 14f, dotPaint)

            // Pulse ring
            val pulseRadius = 24f + (8f * Math.sin(System.currentTimeMillis() / 300.0).toFloat())
            val pulsePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = ContextCompat.getColor(context, R.color.primary)
                alpha = 60
                style = Paint.Style.STROKE
                strokeWidth = 3f
            }
            canvas.drawCircle(driverX, driverY, pulseRadius, pulsePaint)

            // Trigger continuous redraw for pulse animation
            postInvalidateDelayed(50)
        }
    }
}
