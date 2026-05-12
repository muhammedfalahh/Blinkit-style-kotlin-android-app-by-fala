package com.oceanx.groceryapp.animation

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.view.MotionEvent
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import com.oceanx.groceryapp.utils.Constants

object AnimUtils {

    /**
     * Adds scale-down-on-press feedback to a view for tactile feel.
     */
    fun addTouchScale(view: View, scaleFactor: Float = Constants.SCALE_PRESSED) {
        view.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    v.animate()
                        .scaleX(scaleFactor)
                        .scaleY(scaleFactor)
                        .setDuration(Constants.ANIMATION_DURATION_SHORT)
                        .setInterpolator(DecelerateInterpolator())
                        .start()
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    v.animate()
                        .scaleX(Constants.SCALE_NORMAL)
                        .scaleY(Constants.SCALE_NORMAL)
                        .setDuration(Constants.ANIMATION_DURATION_SHORT)
                        .setInterpolator(OvershootInterpolator(2f))
                        .start()
                }
            }
            false // Allow click events to still work
        }
    }

    /**
     * Fades in a view from invisible to visible.
     */
    fun fadeIn(view: View, duration: Long = Constants.ANIMATION_DURATION_MEDIUM) {
        view.alpha = 0f
        view.visibility = View.VISIBLE
        view.animate()
            .alpha(1f)
            .setDuration(duration)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }

    /**
     * Fades out a view and sets visibility to GONE.
     */
    fun fadeOut(view: View, duration: Long = Constants.ANIMATION_DURATION_MEDIUM) {
        view.animate()
            .alpha(0f)
            .setDuration(duration)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .withEndAction { view.visibility = View.GONE }
            .start()
    }

    /**
     * Slides a view up from below with fade.
     */
    fun slideUp(view: View, duration: Long = Constants.ANIMATION_DURATION_MEDIUM) {
        view.translationY = 100f
        view.alpha = 0f
        view.visibility = View.VISIBLE
        view.animate()
            .translationY(0f)
            .alpha(1f)
            .setDuration(duration)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }

    /**
     * Bounces a view in with overshoot.
     */
    fun bounceIn(view: View, duration: Long = Constants.ANIMATION_DURATION_LONG) {
        view.scaleX = 0f
        view.scaleY = 0f
        view.visibility = View.VISIBLE
        view.animate()
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(duration)
            .setInterpolator(OvershootInterpolator(1.5f))
            .start()
    }

    /**
     * Morphs ADD button to quantity selector.
     */
    fun morphToSelector(addButton: View, selectorLayout: View) {
        addButton.animate()
            .scaleX(0f)
            .alpha(0f)
            .setDuration(150)
            .withEndAction {
                addButton.visibility = View.GONE
                selectorLayout.scaleX = 0f
                selectorLayout.alpha = 0f
                selectorLayout.visibility = View.VISIBLE
                selectorLayout.animate()
                    .scaleX(1f)
                    .alpha(1f)
                    .setDuration(200)
                    .setInterpolator(OvershootInterpolator(2f))
                    .start()
            }
            .start()
    }

    /**
     * Morphs quantity selector back to ADD button.
     */
    fun morphToAddButton(selectorLayout: View, addButton: View) {
        selectorLayout.animate()
            .scaleX(0f)
            .alpha(0f)
            .setDuration(150)
            .withEndAction {
                selectorLayout.visibility = View.GONE
                addButton.scaleX = 0f
                addButton.alpha = 0f
                addButton.visibility = View.VISIBLE
                addButton.animate()
                    .scaleX(1f)
                    .alpha(1f)
                    .setDuration(200)
                    .setInterpolator(OvershootInterpolator(2f))
                    .start()
            }
            .start()
    }

    /**
     * Animates cart badge count update with scale bounce.
     */
    fun animateCartBadge(badgeView: View) {
        badgeView.animate()
            .scaleX(1.3f)
            .scaleY(1.3f)
            .setDuration(100)
            .withEndAction {
                badgeView.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(150)
                    .setInterpolator(OvershootInterpolator(3f))
                    .start()
            }
            .start()
    }

    /**
     * Success checkmark animation — scale + rotate.
     */
    fun animateSuccessCheck(view: View) {
        view.scaleX = 0f
        view.scaleY = 0f
        view.rotation = -45f
        view.visibility = View.VISIBLE

        val scaleX = ObjectAnimator.ofFloat(view, "scaleX", 0f, 1f)
        val scaleY = ObjectAnimator.ofFloat(view, "scaleY", 0f, 1f)
        val rotation = ObjectAnimator.ofFloat(view, "rotation", -45f, 0f)

        AnimatorSet().apply {
            playTogether(scaleX, scaleY, rotation)
            duration = 600
            interpolator = OvershootInterpolator(1.5f)
            startDelay = 200
            start()
        }
    }

    /**
     * Staggered fade-in for list items.
     */
    fun staggeredFadeIn(view: View, position: Int) {
        view.alpha = 0f
        view.translationY = 50f
        view.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(Constants.ANIMATION_DURATION_MEDIUM)
            .setStartDelay((position * 50).toLong())
            .setInterpolator(DecelerateInterpolator())
            .start()
    }

    /**
     * Pulse animation for quantity text update.
     */
    fun pulseView(view: View) {
        val scaleUp = ObjectAnimator.ofFloat(view, "scaleX", 1f, 1.2f).apply {
            duration = 100
        }
        val scaleUpY = ObjectAnimator.ofFloat(view, "scaleY", 1f, 1.2f).apply {
            duration = 100
        }
        val scaleDown = ObjectAnimator.ofFloat(view, "scaleX", 1.2f, 1f).apply {
            duration = 150
            interpolator = OvershootInterpolator(3f)
        }
        val scaleDownY = ObjectAnimator.ofFloat(view, "scaleY", 1.2f, 1f).apply {
            duration = 150
            interpolator = OvershootInterpolator(3f)
        }

        AnimatorSet().apply {
            play(scaleUp).with(scaleUpY)
            play(scaleDown).with(scaleDownY).after(scaleUp)
            start()
        }
    }
}
