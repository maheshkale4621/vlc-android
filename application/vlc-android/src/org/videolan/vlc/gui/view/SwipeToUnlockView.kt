/*
 * ************************************************************************
 *  SwipeToUnlockView.kt
 * *************************************************************************
 * Copyright © 2019 VLC authors and VideoLAN
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston MA 02110-1301, USA.
 * ***************************************************************************
 */

package org.videolan.vlc.gui.view

import android.content.Context
import android.util.AttributeSet
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import org.videolan.tools.setGone
import org.videolan.vlc.R

class SwipeToUnlockView : ConstraintLayout {

    private lateinit var onStartTouching: () -> Unit
    private lateinit var onStopTouching: () -> Unit
    private lateinit var onUnlock: () -> Unit

    var isDPADAllowed = true

    private val acceptedKeys = arrayOf(
        KeyEvent.KEYCODE_DPAD_CENTER,
        KeyEvent.KEYCODE_DPAD_DOWN,
        KeyEvent.KEYCODE_DPAD_LEFT,
        KeyEvent.KEYCODE_DPAD_RIGHT,
        KeyEvent.KEYCODE_DPAD_UP,
        KeyEvent.KEYCODE_ENTER,
        KeyEvent.KEYCODE_NUMPAD_ENTER
    )

    constructor(context: Context) : super(context) {
        initialize()
    }

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        initialize()
    }

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle) {
        initialize()
    }

    fun setOnStartTouchingListener(listener: () -> Unit) {
        onStartTouching = listener
    }

    fun setOnStopTouchingListener(listener: () -> Unit) {
        onStopTouching = listener
    }

    fun setOnUnlockListener(listener: () -> Unit) {
        onUnlock = listener
    }

    fun setLockedState(locked: Boolean) {
        findViewById<ImageView>(R.id.swipe_icon).setImageResource(
            if (locked) R.drawable.ic_swipe_unlock else R.drawable.ic_moviq_lock
        )
        contentDescription = if (locked) "Unlock screen" else "Lock screen"
    }

    override fun onKeyUp(keyCode: Int, event: KeyEvent?): Boolean {
        if (isDPADAllowed && keyCode in acceptedKeys) {
            performClick()
            return true
        }
        return super.onKeyUp(keyCode, event)
    }

    private fun initialize() {
        LayoutInflater.from(context).inflate(R.layout.swipe_to_unlock, this, true)
        isClickable = true
        isFocusable = true
        setOnClickListener {
            if (::onStartTouching.isInitialized) onStartTouching.invoke()
            if (::onStopTouching.isInitialized) onStopTouching.invoke()
            if (::onUnlock.isInitialized) onUnlock.invoke()
            setGone()
        }
    }
}
