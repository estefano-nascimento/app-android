package com.xpinc.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import androidx.cardview.widget.CardView;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cells.databinding.SomaCellDraggableBinding;
import com.xpinc.soma.cells.draggable.DragTouchHelperCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0003EDFB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u0016\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR*\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u000fR*\u0010#\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010\u000fR.\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u001d\u001a\u0004\u0018\u00010&8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010-\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010!\"\u0004\b/\u0010\u000fR*\u00100\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00108\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b0\u00102\"\u0004\b3\u0010\u0013R*\u00104\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00108\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00101\u001a\u0004\b4\u00102\"\u0004\b5\u0010\u0013R.\u00107\u001a\u0004\u0018\u0001062\b\u0010\u001d\u001a\u0004\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C"}, d2 = {"Lcom/xpinc/soma/cells/SomaCellDraggable;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/cells/draggable/DragTouchHelperCallback$DragView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", TtmlNode.ATTR_TTS_COLOR, "", "setBackgroundColor", "(I)V", "", "enabled", "setEnabled", "(Z)V", "FlutterError", "()V", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cells/databinding/SomaCellDraggableBinding;", "Lcom/xpinc/soma/cells/databinding/SomaCellDraggableBinding;", "IsEnabledMessage", "Landroid/graphics/drawable/Drawable;", "ColorUtils", "Landroid/graphics/drawable/Drawable;", "value", "dragType", "I", "getDragType", "()I", "setDragType", "textColor", "getTextColor", "setTextColor", "", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textResource", "getTextResource", "setTextResource", "isChecked", "Z", "()Z", "setChecked", "isCheckEnabled", "setCheckEnabled", "Lcom/xpinc/soma/cells/SomaCellDraggable$OnCheckedListener;", "checkedListener", "Lcom/xpinc/soma/cells/SomaCellDraggable$OnCheckedListener;", "getCheckedListener", "()Lcom/xpinc/soma/cells/SomaCellDraggable$OnCheckedListener;", "setCheckedListener", "(Lcom/xpinc/soma/cells/SomaCellDraggable$OnCheckedListener;)V", "Lcom/xpinc/soma/cells/SomaCellDraggable$OnDraggedListener;", "draggedListener", "Lcom/xpinc/soma/cells/SomaCellDraggable$OnDraggedListener;", "getDraggedListener", "()Lcom/xpinc/soma/cells/SomaCellDraggable$OnDraggedListener;", "setDraggedListener", "(Lcom/xpinc/soma/cells/SomaCellDraggable$OnDraggedListener;)V", "Companion", "OnCheckedListener", "OnDraggedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellDraggable extends CardView implements DragTouchHelperCallback.DragView {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Drawable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaCellDraggableBinding IsEnabledMessage;
    private OnCheckedListener checkedListener;
    private int dragType;
    private OnDraggedListener draggedListener;
    private boolean isCheckEnabled;
    private boolean isChecked;
    private String text;
    private int textColor;
    private int textResource;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/cells/SomaCellDraggable$OnCheckedListener;", "", "Lcom/xpinc/soma/cells/SomaCellDraggable;", "p0", "", "p1", "", "ColorUtilsCompanion", "(Lcom/xpinc/soma/cells/SomaCellDraggable;Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnCheckedListener {
        void ColorUtilsCompanion(SomaCellDraggable p0, boolean p1);
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/xpinc/soma/cells/SomaCellDraggable$OnDraggedListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnDraggedListener {
    }

    public /* synthetic */ SomaCellDraggable(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCellDraggable(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaCellDraggableBinding somaCellDraggableBindingColorUtils = SomaCellDraggableBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCellDraggableBindingColorUtils, "");
        this.IsEnabledMessage = somaCellDraggableBindingColorUtils;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionStub, i, i2);
        setText(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSession_Parcel));
        setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        setChecked(typedArrayObtainStyledAttributes.getBoolean(R.styleable.IMediaSessionDefault, false));
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, true));
        setCheckEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.IMediaControllerCallback_Parcel, true));
        setDragType(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatCallbackMessageHandler, 0));
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.SomaCellDraggable$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCellDraggable.IsEnabledMessage(this.ColorUtils, view);
            }
        });
        this.IsEnabledMessageCompanion = getBackground();
        setBackground(null);
        this.isCheckEnabled = true;
    }

    public final void setDragType(int i) {
        this.dragType = i;
        if (i == 0) {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setVisibility(8);
            this.IsEnabledMessage.WakelockPlusApi.setVisibility(0);
        } else if (i == 1) {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setVisibility(0);
            this.IsEnabledMessage.WakelockPlusApi.setVisibility(8);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int color) {
        this.IsEnabledMessage.ColorUtilsCompanion.setBackgroundColor(color);
    }

    public final void setTextColor(int i) {
        this.textColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTextColor(i);
    }

    public final void setText(String str) {
        this.text = str;
        this.IsEnabledMessage.IsEnabledMessage.setText(str);
    }

    public final void setTextResource(int i) {
        this.textResource = i;
        this.IsEnabledMessage.IsEnabledMessage.setText(i);
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
        this.IsEnabledMessage.WakelockPlusApi.setChecked(z);
        if (this.isChecked) {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setImageResource(R.drawable.ColorUtils);
        } else {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setImageResource(R.drawable.ColorUtilsCompanion);
        }
    }

    public final void setCheckEnabled(boolean z) {
        this.isCheckEnabled = z;
        this.IsEnabledMessage.WakelockPlusApi.setEnabled(this.isCheckEnabled);
        if (this.isCheckEnabled) {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setAlpha(1.0f);
        } else {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setAlpha(0.2f);
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean enabled) {
        this.IsEnabledMessage.WakelockPlusApi.setEnabled(enabled);
        if (enabled) {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setAlpha(1.0f);
            this.IsEnabledMessage.ColorUtils.setAlpha(1.0f);
        } else {
            this.IsEnabledMessage.IsEnabledMessageCompanion.setAlpha(0.2f);
            this.IsEnabledMessage.ColorUtils.setAlpha(0.2f);
        }
        super.setEnabled(enabled);
    }

    @Override // com.xpinc.soma.cells.draggable.DragTouchHelperCallback.DragView
    public final void FlutterError() {
        setBackground(this.IsEnabledMessageCompanion);
    }

    @Override // com.xpinc.soma.cells.draggable.DragTouchHelperCallback.DragView
    public final void IsEnabledMessageCompanion() {
        setBackground(null);
    }

    public final void setCheckedListener(OnCheckedListener onCheckedListener) {
        this.checkedListener = onCheckedListener;
        this.IsEnabledMessage.WakelockPlusApi.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xpinc.soma.cells.SomaCellDraggable$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SomaCellDraggable.ColorUtils(this.FlutterError, z);
            }
        });
    }

    public static /* synthetic */ void ColorUtils(SomaCellDraggable somaCellDraggable, boolean z) {
        Intrinsics.checkNotNullParameter(somaCellDraggable, "");
        OnCheckedListener onCheckedListener = somaCellDraggable.checkedListener;
        if (onCheckedListener != null) {
            onCheckedListener.ColorUtilsCompanion(somaCellDraggable, z);
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaCellDraggable somaCellDraggable, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCellDraggable, "");
            if (somaCellDraggable.isEnabled()) {
                somaCellDraggable.setChecked(!somaCellDraggable.isChecked);
                OnCheckedListener onCheckedListener = somaCellDraggable.checkedListener;
                if (onCheckedListener != null) {
                    onCheckedListener.ColorUtilsCompanion(somaCellDraggable, somaCellDraggable.isChecked);
                }
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setDraggedListener(OnDraggedListener onDraggedListener) {
        this.draggedListener = onDraggedListener;
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: isCheckEnabled, reason: from getter */
    public final boolean getIsCheckEnabled() {
        return this.isCheckEnabled;
    }

    public final int getTextResource() {
        return this.textResource;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final String getText() {
        return this.text;
    }

    public final OnDraggedListener getDraggedListener() {
        return this.draggedListener;
    }

    public final int getDragType() {
        return this.dragType;
    }

    public final OnCheckedListener getCheckedListener() {
        return this.checkedListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellDraggable(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellDraggable(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellDraggable(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
