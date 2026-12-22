package com.kdt.mcgui;

import android.app.Activity;
import android.content.*;
import android.graphics.*;
import android.util.*;
import android.view.View;

import androidx.core.content.res.ResourcesCompat;

import net.kdt.pojavlaunch.R;

public class MineButton extends androidx.appcompat.widget.AppCompatButton
{
	
	public MineButton(Context ctx) {
		this(ctx, null);
	}
	
	public MineButton(Context ctx, AttributeSet attrs) {
		super(ctx, attrs);
		init();
		fixOnClick(attrs);
	}

	public void init() {
		setTypeface(ResourcesCompat.getFont(getContext(), R.font.noto_sans_bold));
	}


	// Below Android 5, AppCompat wraps the context, so android:onClick
	// can't find the activity's method. Look it up ourselves.
	private void fixOnClick(AttributeSet attrs) {
		if (attrs == null) return;
		final String name = attrs.getAttributeValue("http://schemas.android.com/apk/res/android", "onClick");
		if (name == null) return;
		setOnClickListener(view -> {
			Context c = view.getContext();
			while (!(c instanceof Activity) && c instanceof ContextWrapper) {
				c = ((ContextWrapper) c).getBaseContext();
			}
			try {
				c.getClass().getMethod(name, View.class).invoke(c, view);
			} catch (Exception e) {
				throw new IllegalStateException("onClick failed: " + name, e);
			}
		});
	}
}
