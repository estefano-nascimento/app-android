package br.com.xp.components.keyboard.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import br.com.xp.xpviewcomponents.databinding.LoginLegacyKeyboardComponentBinding;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 12\u00020\u00012\u00020\u0002:\u000221B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\u0015J\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\u0015J\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'R\u0014\u0010!\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010+R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R\u0018\u0010\u0014\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0016\u0010 \u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010*R\u0016\u0010\u001e\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010/R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00100"}, d2 = {"Lbr/com/xp/components/keyboard/view/KeyboardView;", "Landroid/widget/RelativeLayout;", "Lbr/com/xp/components/keyboard/view/KeyAdapterListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "keyboardComponentEnum", "", "setStatus", "(I)V", "setStatusAndNotify", "", "Lbr/com/xp/components/keyboard/model/Key;", "listKey", "setKeyList", "(Ljava/util/List;)V", "ColorUtils", "()V", "FlutterError", "()I", "IsEnabledMessage", "()Ljava/util/List;", "WakelockPlusApiCodec", "WakelockPlusApi", "IsEnabledMessageCompanion", "p0", "ToggleMessage", "ToggleMessageCompanion", "Messages_gKt", "ColorUtilsCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanion", "Lbr/com/xp/components/keyboard/view/KeyboardListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "(Lbr/com/xp/components/keyboard/view/KeyboardListener;)V", "Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyKeyboardComponentBinding;", "Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyKeyboardComponentBinding;", "I", "Ljava/util/List;", "", "Lbr/com/xp/components/keyboard/view/KeyboardListener;", "", "Z", "Ljava/lang/Integer;", "Companion", "KeyboardVisibility"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KeyboardView extends RelativeLayout implements KeyAdapterListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LoginLegacyKeyboardComponentBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Integer ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private List<Key> IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private KeyboardListener ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final List<Key> FlutterError;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i2) | i3 | i);
        int i8 = ~((~i3) | i2);
        int i9 = ~i;
        int i10 = i8 | (~(i9 | i2));
        int i11 = ~(i9 | i3);
        int i12 = i2 + i3 + i4 + ((-1568348280) * i6) + (1617068012 * i5);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i2) - 739508224) + (1544986862 * i3) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i4) + ((-1885339648) * i6) + (1743781888 * i5) + (858456064 * i13);
        int i15 = (i2 * (-973781596)) + 539565670 + (i3 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i4 * (-973780651)) + (i6 * 424585256) + (i5 * 537576796) + (i13 * 1078394880);
        int i16 = i14 + (i15 * i15 * 192741376);
        if (i16 != 1) {
            return i16 != 2 ? IsEnabledMessage(objArr) : FlutterError(objArr);
        }
        KeyboardView keyboardView = (KeyboardView) objArr[0];
        int i17 = 2 % 2;
        int i18 = WakelockPlusApiCodec + 83;
        ToggleMessageCompanion = i18 % 128;
        int i19 = i18 % 2;
        RelativeLayout relativeLayout = keyboardView.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        KotlinExtensionsKt.ToggleMessageCompanion(relativeLayout);
        ProgressBar progressBar = keyboardView.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(progressBar, "");
        KotlinExtensionsKt.ToggleMessageCompanion(progressBar);
        GridView gridView = keyboardView.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(gridView, "");
        KotlinExtensionsKt.ColorUtils(gridView);
        LinearLayout linearLayout = keyboardView.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.ColorUtils(linearLayout);
        int i20 = WakelockPlusApiCodec + 51;
        ToggleMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardView(Context context, AttributeSet attributeSet) {
        Integer numValueOf;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        LoginLegacyKeyboardComponentBinding loginLegacyKeyboardComponentBindingFlutterError = LoginLegacyKeyboardComponentBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(loginLegacyKeyboardComponentBindingFlutterError, "");
        this.ColorUtilsCompanion = loginLegacyKeyboardComponentBindingFlutterError;
        this.IsEnabledMessageCompanion = 2;
        this.IsEnabledMessage = CollectionsKt.emptyList();
        this.FlutterError = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplApi212, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplApi216, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessageCompanion));
        this.Messages_gKt = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatMediaBrowserImplApi217, 0);
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaBrowserCompatMediaBrowserImplApi217, 0);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaBrowserImplApi215, false);
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplApi23, 0);
        if (color2 != 0) {
            numValueOf = Integer.valueOf(color2);
            int i = WakelockPlusApiCodec + 103;
            ToggleMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 2 % 2;
            }
        } else {
            int i3 = WakelockPlusApiCodec + 17;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            numValueOf = null;
        }
        this.ToggleMessageCompanion = numValueOf;
        typedArrayObtainStyledAttributes.recycle();
        WakelockPlusApiCodec();
        FlutterError(x.b.ColorUtilsCompanion(), -1265484355, new Object[]{this, Integer.valueOf(color)}, 1265484357, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion());
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/keyboard/view/KeyboardView$KeyboardVisibility;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class KeyboardVisibility {
        private static int ColorUtilsCompanion = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static int IsEnabledMessageCompanion = 1;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/keyboard/view/KeyboardView$KeyboardVisibility$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 3 / 0;
            }
        }
    }

    public final void setStatusAndNotify(int keyboardComponentEnum) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion = keyboardComponentEnum;
            WakelockPlusApiCodec();
            int i3 = 93 / 0;
        } else {
            this.IsEnabledMessageCompanion = keyboardComponentEnum;
            WakelockPlusApiCodec();
        }
        int i4 = ToggleMessageCompanion + 37;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setKeyList(List<Key> listKey) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listKey, "");
        this.IsEnabledMessage = listKey;
        ColorUtils();
        int i4 = ToggleMessageCompanion + 19;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(KeyboardView keyboardView, View view, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(keyboardView, "");
        view.performHapticFeedback(1);
        if (i != 5) {
            keyboardView.ColorUtils(i);
            return;
        }
        int i3 = ToggleMessageCompanion + 79;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        keyboardView.ColorUtilsCompanion();
        int i5 = WakelockPlusApiCodec + 17;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean ColorUtils(KeyboardView keyboardView, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 113;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(keyboardView, "");
            if (i != 5) {
                return true;
            }
        } else {
            Intrinsics.checkNotNullParameter(keyboardView, "");
            if (i != 5) {
                return true;
            }
        }
        keyboardView.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = ToggleMessageCompanion + 83;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: br.com.xp.components.keyboard.view.KeyboardView$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 29;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    KeyboardView.$r8$lambda$MLR0syjWj6THINTkBM6nsc0HdtU(this.ColorUtilsCompanion, adapterView, view, i2, j);
                } else {
                    KeyboardView.$r8$lambda$MLR0syjWj6THINTkBM6nsc0HdtU(this.ColorUtilsCompanion, adapterView, view, i2, j);
                    int i5 = 24 / 0;
                }
            }
        });
        this.ColorUtilsCompanion.ColorUtilsCompanion.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: br.com.xp.components.keyboard.view.KeyboardView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view, int i2, long j) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return KeyboardView.$r8$lambda$DmoeChUWhFT2ZrNbvNh6JUbUTjk(this.ColorUtils, adapterView, view, i2, j);
                }
                KeyboardView.$r8$lambda$DmoeChUWhFT2ZrNbvNh6JUbUTjk(this.ColorUtils, adapterView, view, i2, j);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtilsCompanion.ColorUtilsCompanion.setAdapter((ListAdapter) new KeyAdapter(this, this.IsEnabledMessage, this, FlutterError(), this.WakelockPlusApiCompanion, this.ToggleMessageCompanion));
        int i2 = WakelockPlusApiCodec + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final int FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 107;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(!this.ToggleMessage)) {
            return R.layout.ICustomTabsCallbackStub;
        }
        if (this.Messages_gKt != 0) {
            return R.layout.CoroutineDebuggingKt;
        }
        int i4 = i2 + 5;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return R.layout.ICustomTabsCallback;
    }

    public final List<Key> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<Key> list = CollectionsKt.toList(this.FlutterError);
        this.FlutterError.clear();
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 == 0) {
            WakelockPlusApi();
            return;
        }
        int i3 = WakelockPlusApiCodec + 1;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0 ? i2 == 1 : i2 == 1) {
            ToggleMessage();
            return;
        }
        if (i2 == 2) {
            Messages_gKt();
            return;
        }
        if (i2 == 3) {
            FlutterError(x.b.ColorUtilsCompanion(), -1456848928, new Object[]{this}, 1456848929, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion());
            int i4 = ToggleMessageCompanion + 95;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayout = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        KotlinExtensionsKt.ToggleMessageCompanion(relativeLayout);
        LinearLayout linearLayout = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.ToggleMessageCompanion(linearLayout);
        GridView gridView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(gridView, "");
        KotlinExtensionsKt.ColorUtils(gridView);
        ProgressBar progressBar = this.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(progressBar, "");
        KotlinExtensionsKt.ColorUtils(progressBar);
        IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCodec + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.keyboard.view.KeyboardView$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    KeyboardView.$r8$lambda$IOsoYiRMANUvQ83XWYPIho_8gy4(this.FlutterError, view);
                    throw null;
                }
                KeyboardView.$r8$lambda$IOsoYiRMANUvQ83XWYPIho_8gy4(this.FlutterError, view);
                int i4 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(KeyboardView keyboardView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(keyboardView, "");
        KeyboardListener keyboardListener = keyboardView.ColorUtils;
        if (keyboardListener != null) {
            int i2 = ToggleMessageCompanion + 21;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            keyboardListener.IsEnabledMessage();
            int i4 = WakelockPlusApiCodec + 35;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        keyboardView.setStatusAndNotify(3);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        KeyboardView keyboardView = (KeyboardView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 5;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            keyboardView.ColorUtilsCompanion.IsEnabledMessageCompanion.setButtonTextColor(iIntValue);
            obj.hashCode();
            throw null;
        }
        keyboardView.ColorUtilsCompanion.IsEnabledMessageCompanion.setButtonTextColor(iIntValue);
        int i3 = ToggleMessageCompanion + 113;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayout = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        KotlinExtensionsKt.ToggleMessageCompanion(relativeLayout);
        GridView gridView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(gridView, "");
        KotlinExtensionsKt.ToggleMessageCompanion(gridView);
        LinearLayout linearLayout = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.ColorUtils(linearLayout);
        ProgressBar progressBar = this.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(progressBar, "");
        KotlinExtensionsKt.ColorUtils(progressBar);
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayout = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        KotlinExtensionsKt.ColorUtils(relativeLayout);
        LinearLayout linearLayout = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.ColorUtils(linearLayout);
        GridView gridView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(gridView, "");
        KotlinExtensionsKt.ColorUtils(gridView);
        ProgressBar progressBar = this.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(progressBar, "");
        KotlinExtensionsKt.ColorUtils(progressBar);
        int i4 = ToggleMessageCompanion + 125;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.components.keyboard.view.KeyAdapterListener
    public final void ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.add(this.IsEnabledMessage.get(p0));
            WakelockPlusApiCompanion();
        } else {
            this.FlutterError.add(this.IsEnabledMessage.get(p0));
            WakelockPlusApiCompanion();
            throw null;
        }
    }

    @Override // br.com.xp.components.keyboard.view.KeyAdapterListener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.size();
            throw null;
        }
        if (this.FlutterError.size() > 0) {
            this.FlutterError.remove(r1.size() - 1);
            WakelockPlusApiCompanion();
            int i3 = WakelockPlusApiCodec + 7;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.clear();
        WakelockPlusApiCompanion();
        int i4 = WakelockPlusApiCodec + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder();
        List<Key> list = this.FlutterError;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        for (Key key : list) {
            sb.append(" •");
            arrayList.add(sb);
        }
        KeyboardListener keyboardListener = this.ColorUtils;
        if (keyboardListener != null) {
            int i4 = ToggleMessageCompanion + 45;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            keyboardListener.FlutterError(string);
        }
        int i6 = WakelockPlusApiCodec + 65;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/keyboard/view/KeyboardView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        KeyboardView keyboardView = (KeyboardView) objArr[0];
        View view = (View) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onItemClick_enter(view, iIntValue);
        try {
            IsEnabledMessage(keyboardView, view, iIntValue);
            Callback.onItemClick_exit();
            int i4 = ToggleMessageCompanion + 111;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 25 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onItemClick_exit();
            throw th;
        }
    }

    public final void setStatus(int keyboardComponentEnum) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 81;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = keyboardComponentEnum;
        int i5 = i2 + 49;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setListener(KeyboardListener keyboardListener) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(keyboardListener, "");
        this.ColorUtils = keyboardListener;
        int i4 = ToggleMessageCompanion + 89;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
    }

    private final void ToggleMessageCompanion() {
        FlutterError(x.b.ColorUtilsCompanion(), -1456848928, new Object[]{this}, 1456848929, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion());
    }

    private final void IsEnabledMessageCompanion(int p0) {
        FlutterError(x.b.ColorUtilsCompanion(), -1265484355, new Object[]{this, Integer.valueOf(p0)}, 1265484357, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion());
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(KeyboardView keyboardView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(keyboardView);
                Callback.onClick_exit();
                int i4 = 36 / 0;
            } else {
                ColorUtils(keyboardView);
                Callback.onClick_exit();
            }
            int i5 = ToggleMessageCompanion + 37;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$MLR0syjWj6THINTkBM6nsc0HdtU(KeyboardView keyboardView, AdapterView adapterView, View view, int i, long j) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 47;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        FlutterError(x.b.ColorUtilsCompanion(), 223385458, new Object[]{keyboardView, view, Integer.valueOf(i)}, -223385458, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion());
        int i5 = WakelockPlusApiCodec + 79;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void $r8$lambda$IOsoYiRMANUvQ83XWYPIho_8gy4(KeyboardView keyboardView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(keyboardView, view);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$DmoeChUWhFT2ZrNbvNh6JUbUTjk(KeyboardView keyboardView, AdapterView adapterView, View view, int i, long j) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 43;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean zColorUtils = ColorUtils(keyboardView, i);
        int i5 = ToggleMessageCompanion + 1;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return zColorUtils;
    }
}
