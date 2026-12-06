package com.example.geoquiz

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PathMeasure
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat


class CurvedTextView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    var text: String = ""
        set(value) { field = value; invalidate() }
    var textSizeSp: Float = 36f
        set(value) { field = value; invalidate() }
    var archDepth: Float = 0.5f
        set(value) { field = value; invalidate() }

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG)

    init {
        val font = ResourcesCompat.getFont(context, R.font.geo_round_bold)
        fillPaint.typeface = font
        fillPaint.color = ContextCompat.getColor(context, R.color.navy)
        strokePaint.typeface = font
        strokePaint.color = ContextCompat.getColor(context, R.color.white)
        strokePaint.style = Paint.Style.STROKE
        strokePaint.strokeJoin = Paint.Join.ROUND
    }

    override fun onDraw(canvas: Canvas) {
        val w = width.toFloat()
        val h = height.toFloat()

        val baseY = h * 0.80f
        val path = Path()
        path.moveTo(w * 0.04f, baseY)
        path.quadTo(w / 2f, baseY - h * archDepth * 2f, w * 0.96f, baseY)
        val length = PathMeasure(path, false).length

        var size = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_SP, textSizeSp, resources.displayMetrics)
        fillPaint.textSize = size
        while (size > 10f && fillPaint.measureText(text) > length * 0.94f) {
            size -= 2f
            fillPaint.textSize = size
        }
        strokePaint.textSize = size
        strokePaint.strokeWidth = size * 0.22f

        val offset = (length - fillPaint.measureText(text)) / 2f   // по центру дуги
        canvas.drawTextOnPath(text, path, offset, 0f, strokePaint)
        canvas.drawTextOnPath(text, path, offset, 0f, fillPaint)
    }
}
