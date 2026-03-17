package br.com.xp.components;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import br.com.xp.xpviewcomponents.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xp/components/XPChooseBox;", "Landroidx/appcompat/widget/AppCompatCheckBox;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/CompoundButton;", "p0", "", "p1", "", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "IsEnabledMessageCompanion", "()V", "state", "setState", "(I)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "IsEnabledMessage", "I", "ColorUtilsCompanion", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPChooseBox extends AppCompatCheckBox implements CompoundButton.OnCheckedChangeListener {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private CompoundButton.OnCheckedChangeListener IsEnabledMessageCompanion;
    private int IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPChooseBox(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = -1;
        IsEnabledMessage();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPChooseBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessage = -1;
        IsEnabledMessage();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPChooseBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.IsEnabledMessage = -1;
        IsEnabledMessage();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPChooseBox$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton p0, boolean p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = this.IsEnabledMessage;
        if (i2 != -1) {
            int i3 = FlutterError + 121;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0 ? i2 == 2 : i2 == 3) {
                setState(-1);
                return;
            } else if (i2 == 3) {
                setState(-1);
                return;
            }
        } else {
            setState(2);
        }
        int i4 = Messages_gKt + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setState(int state) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (this.IsEnabledMessage != state) {
            int i5 = i2 + 103;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                this.IsEnabledMessage = state;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.IsEnabledMessage = state;
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.IsEnabledMessageCompanion;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
                int i6 = Messages_gKt + 93;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            IsEnabledMessage();
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = R.drawable.WakelockPlusApiCodec;
        int i3 = this.IsEnabledMessage;
        if (i3 == -1) {
            i2 = R.drawable.WakelockPlusApiCodec;
        } else {
            int i4 = FlutterError + 45;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            if (i3 == 2) {
                i2 = R.drawable.ToggleMessageCompanion;
            } else if (i3 == 3) {
                i2 = R.drawable.ArtificialStackFrames;
            }
        }
        setButtonDrawable(i2);
        int i6 = FlutterError + 41;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // android.widget.CompoundButton
    public final void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = listener;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 41;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 109;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
