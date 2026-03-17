package com.jakewharton.rxbinding2.widget;

import android.view.KeyEvent;
import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class TextViewEditorActionEvent {
    public abstract KeyEvent ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract TextView IsEnabledMessageCompanion();

    public static TextViewEditorActionEvent IsEnabledMessageCompanion(TextView textView, int i, KeyEvent keyEvent) {
        return new AutoValue_TextViewEditorActionEvent(textView, i, keyEvent);
    }

    TextViewEditorActionEvent() {
    }
}
