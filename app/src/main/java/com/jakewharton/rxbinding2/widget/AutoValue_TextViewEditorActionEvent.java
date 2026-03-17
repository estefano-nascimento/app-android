package com.jakewharton.rxbinding2.widget;

import android.view.KeyEvent;
import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TextViewEditorActionEvent extends TextViewEditorActionEvent {
    private final KeyEvent ColorUtils;
    private final TextView ColorUtilsCompanion;
    private final int IsEnabledMessage;

    AutoValue_TextViewEditorActionEvent(TextView textView, int i, KeyEvent keyEvent) {
        if (textView == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtilsCompanion = textView;
        this.IsEnabledMessage = i;
        this.ColorUtils = keyEvent;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextViewEditorActionEvent{view=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", actionId=");
        sb.append(this.IsEnabledMessage);
        sb.append(", keyEvent=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextViewEditorActionEvent)) {
            return false;
        }
        TextViewEditorActionEvent textViewEditorActionEvent = (TextViewEditorActionEvent) obj;
        if (this.ColorUtilsCompanion.equals(textViewEditorActionEvent.IsEnabledMessageCompanion()) && this.IsEnabledMessage == textViewEditorActionEvent.FlutterError()) {
            KeyEvent keyEvent = this.ColorUtils;
            if (keyEvent == null) {
                if (textViewEditorActionEvent.ColorUtilsCompanion() == null) {
                    return true;
                }
            } else if (keyEvent.equals(textViewEditorActionEvent.ColorUtilsCompanion())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int i = this.IsEnabledMessage;
        KeyEvent keyEvent = this.ColorUtils;
        return ((((iHashCode ^ 1000003) * 1000003) ^ i) * 1000003) ^ (keyEvent == null ? 0 : keyEvent.hashCode());
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewEditorActionEvent
    public final TextView IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewEditorActionEvent
    public final KeyEvent ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewEditorActionEvent
    public final int FlutterError() {
        return this.IsEnabledMessage;
    }
}
