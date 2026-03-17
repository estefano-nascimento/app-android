package br.com.xp.components;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000b\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0014R\u0014\u0010\r\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\t\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xp/components/XPCopyableItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "FlutterError", "()V", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "text", "setTitleText", "(Ljava/lang/String;)V", "", "p0", "(I)V", "setHeaderText", TtmlNode.ATTR_TTS_COLOR, "setHeaderTextColor", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "IsEnabledMessage", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "Lbr/com/xp/components/CopyableListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/components/CopyableListener;", "getListener", "()Lbr/com/xp/components/CopyableListener;", "setListener", "(Lbr/com/xp/components/CopyableListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCopyableItem extends ConstraintLayout {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TextView IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextView ColorUtils;
    private final ImageView FlutterError;
    private final TextView IsEnabledMessage;
    private CopyableListener listener;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = i7 | i5;
        int i9 = (~i8) | (~(i7 | i2));
        int i10 = (~((~i2) | i7 | (~i5))) | (~(i3 | i5));
        int i11 = i3 + i5 + i + ((-540997959) * i6) + (162607451 * i4);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i3) + 1723858944 + (1667710703 * i5) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i) + ((-672137216) * i6) + (483393536 * i4) + (377683968 * i12);
        int i14 = (i3 * 228155117) + 240245784 + (i5 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i * 228155391) + (i6 * (-329950905)) + (i4 * (-2026639707)) + (i12 * 159186944);
        if (i13 + (i14 * i14 * (-1451425792)) == 1) {
            return IsEnabledMessage(objArr);
        }
        XPCopyableItem xPCopyableItem = (XPCopyableItem) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i15 = 2 % 2;
        int i16 = IsEnabledMessageCompanion + 15;
        WakelockPlusApiCompanion = i16 % 128;
        int i17 = i16 % 2;
        TextView textView = xPCopyableItem.IsEnabledMessageCompanion;
        if (textView != null) {
            textView.setTextColor(iIntValue);
            int i18 = IsEnabledMessageCompanion + 67;
            WakelockPlusApiCompanion = i18 % 128;
            int i19 = i18 % 2;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPCopyableItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LocalOnBackPressedDispatcherOwnerLocalOnBackPressedDispatcherOwner1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.LocalFullyDrawnReporterOwnerLocalFullyDrawnReporterOwner1);
        if (string == null) {
            int i = IsEnabledMessageCompanion + 123;
            WakelockPlusApiCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
            string = "";
        }
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.PredictiveBackHandlerKtPredictiveBackHandler21, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ICustomTabsService)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ManagedActivityResultLauncher);
        if (string2 != null) {
            int i3 = WakelockPlusApiCompanion + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            string2 = "";
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackInstance, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ICustomTabsService)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) this, true);
        this.IsEnabledMessageCompanion = (TextView) findViewById(R.id.AudioAttributesImplBaseParcelizer);
        this.IsEnabledMessage = (TextView) findViewById(R.id.read);
        this.FlutterError = (ImageView) findViewById(R.id.ICustomTabsCallbackStub);
        this.ColorUtils = (TextView) findViewById(R.id.AudioAttributesImplApi26Parcelizer);
        setTitleText(string);
        Object[] objArr = {this, Integer.valueOf(color)};
        ColorUtilsCompanion(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1555917478, BinarySearchSeeker.ColorUtils(), objArr, -1555917478, BinarySearchSeeker.ColorUtils());
        setHeaderText(string2);
        setHeaderTextColor(color2);
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPCopyableItem$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 7;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    XPCopyableItem.m108$r8$lambda$RWSztvEzmf7DNZpTn4TYfAMGk8(this.IsEnabledMessageCompanion, view);
                    int i7 = 24 / 0;
                } else {
                    XPCopyableItem.m108$r8$lambda$RWSztvEzmf7DNZpTn4TYfAMGk8(this.IsEnabledMessageCompanion, view);
                }
                int i8 = FlutterError + 39;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtilsCompanion(XPCopyableItem xPCopyableItem) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPCopyableItem, "");
            xPCopyableItem.FlutterError();
            int i3 = 76 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xPCopyableItem, "");
            xPCopyableItem.FlutterError();
        }
        int i4 = IsEnabledMessageCompanion + 79;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText("label", this.IsEnabledMessageCompanion.getText().toString());
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        CopyableListener copyableListener = this.listener;
        if (copyableListener != null) {
            int i2 = WakelockPlusApiCompanion + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                copyableListener.onItemCopyed(this.ColorUtils.getText().toString());
                int i3 = 33 / 0;
            } else {
                copyableListener.onItemCopyed(this.ColorUtils.getText().toString());
            }
        }
        ColorUtils();
        int i4 = IsEnabledMessageCompanion + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(XPCopyableItem xPCopyableItem) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPCopyableItem, "");
            xPCopyableItem.ColorUtilsCompanion();
            unit = Unit.INSTANCE;
            int i3 = 10 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xPCopyableItem, "");
            xPCopyableItem.ColorUtilsCompanion();
            unit = Unit.INSTANCE;
        }
        int i4 = IsEnabledMessageCompanion + 25;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ColorUtils(XPCopyableItem xPCopyableItem) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPCopyableItem, "");
        int iColorUtils = BinarySearchSeeker.ColorUtils();
        ColorUtilsCompanion(BinarySearchSeeker.ColorUtils(), iColorUtils, 495808603, BinarySearchSeeker.ColorUtils(), new Object[]{xPCopyableItem}, -495808602, BinarySearchSeeker.ColorUtils());
        int i4 = IsEnabledMessageCompanion + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        Completable completableTimer = Completable.timer(1L, TimeUnit.SECONDS, AndroidSchedulers.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xp.components.XPCopyableItem$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM109$r8$lambda$PZqtkc3H8sB9VzLZP5nRNG8tV0 = XPCopyableItem.m109$r8$lambda$PZqtkc3H8sB9VzLZP5nRNG8tV0(this.ColorUtils, (Disposable) obj);
                int i5 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM109$r8$lambda$PZqtkc3H8sB9VzLZP5nRNG8tV0;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableDoFinally = completableTimer.doOnSubscribe(new Consumer() { // from class: br.com.xp.components.XPCopyableItem$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    XPCopyableItem.$r8$lambda$A3bislxJ6rBEOpOJHrYYKJd5BK4(function1, obj);
                    throw null;
                }
                XPCopyableItem.$r8$lambda$A3bislxJ6rBEOpOJHrYYKJd5BK4(function1, obj);
                int i4 = IsEnabledMessage + 117;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 85 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.components.XPCopyableItem$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPCopyableItem.m110$r8$lambda$lHJzzCNvtoDCd2cVoKplr2DAxg(this.FlutterError);
                int i5 = ColorUtilsCompanion + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 49 / 0;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xp.components.XPCopyableItem$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                XPCopyableItem.$r8$lambda$Onnn47MxzPBtQq3Wsu4TUoqdBwU();
                int i5 = ColorUtils + 107;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.components.XPCopyableItem$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                IsEnabledMessageCompanion = i3 % 128;
                Throwable th = (Throwable) obj;
                if (i3 % 2 != 0) {
                    return XPCopyableItem.$r8$lambda$HjQTpNNMCLAvjPnwVytVtItMqG0(th);
                }
                XPCopyableItem.$r8$lambda$HjQTpNNMCLAvjPnwVytVtItMqG0(th);
                throw null;
            }
        };
        completableDoFinally.subscribe(action, new Consumer() { // from class: br.com.xp.components.XPCopyableItem$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                XPCopyableItem.$r8$lambda$KR9lW6__tJ1SqIggEaFQnH4RmyQ(function12, obj);
                if (i4 != 0) {
                    int i5 = 56 / 0;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 23;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 111;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.animate().alpha(1.0f).setDuration(600L).start();
        this.FlutterError.setImageResource(R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int i4 = IsEnabledMessageCompanion + 17;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPCopyableItem xPCopyableItem = (XPCopyableItem) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        xPCopyableItem.IsEnabledMessage.animate().alpha(0.0f).setDuration(600L).start();
        xPCopyableItem.FlutterError.setImageResource(R.drawable.WakelockPlusApiCompanioncodec2);
        int i4 = WakelockPlusApiCompanion + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[PHI: r1
      0x0022: PHI (r1v5 android.widget.TextView) = (r1v4 android.widget.TextView), (r1v7 android.widget.TextView) binds: [B:8:0x0020, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTitleText(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPCopyableItem.WakelockPlusApiCompanion
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xp.components.XPCopyableItem.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            android.widget.TextView r1 = r4.IsEnabledMessageCompanion
            r2 = 7
            int r2 = r2 / 0
            if (r1 == 0) goto L35
            goto L22
        L1b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            android.widget.TextView r1 = r4.IsEnabledMessageCompanion
            if (r1 == 0) goto L35
        L22:
            int r2 = br.com.xp.components.XPCopyableItem.WakelockPlusApiCompanion
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xp.components.XPCopyableItem.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r1.setText(r5)
            if (r2 != 0) goto L33
            goto L35
        L33:
            r5 = 0
            throw r5
        L35:
            int r5 = br.com.xp.components.XPCopyableItem.IsEnabledMessageCompanion
            int r5 = r5 + 91
            int r1 = r5 % 128
            br.com.xp.components.XPCopyableItem.WakelockPlusApiCompanion = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPCopyableItem.setTitleText(java.lang.String):void");
    }

    public final void setHeaderText(String text) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        TextView textView = this.ColorUtils;
        if (textView != null) {
            int i4 = WakelockPlusApiCompanion + 1;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            textView.setText(text);
            if (i5 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setHeaderTextColor(int color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        TextView textView = this.ColorUtils;
        if (textView != null) {
            int i5 = i2 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            textView.setTextColor(color);
            if (i6 != 0) {
                int i7 = 41 / 0;
            }
        }
        int i8 = WakelockPlusApiCompanion + 95;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    public final void setListener(CopyableListener copyableListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.listener = copyableListener;
        int i5 = i2 + 117;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final CopyableListener getListener() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        CopyableListener copyableListener = this.listener;
        int i5 = i3 + 13;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return copyableListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int iColorUtils = BinarySearchSeeker.ColorUtils();
        ColorUtilsCompanion(BinarySearchSeeker.ColorUtils(), iColorUtils, 495808603, BinarySearchSeeker.ColorUtils(), new Object[]{this}, -495808602, BinarySearchSeeker.ColorUtils());
    }

    private final void ColorUtils(int p0) {
        Object[] objArr = {this, Integer.valueOf(p0)};
        ColorUtilsCompanion(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1555917478, BinarySearchSeeker.ColorUtils(), objArr, -1555917478, BinarySearchSeeker.ColorUtils());
    }

    private static /* synthetic */ void ColorUtils(XPCopyableItem xPCopyableItem, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(xPCopyableItem);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 33;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$lHJzzCN-vtoDCd2cVoKplr2DAxg, reason: not valid java name */
    public static /* synthetic */ void m110$r8$lambda$lHJzzCNvtoDCd2cVoKplr2DAxg(XPCopyableItem xPCopyableItem) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPCopyableItem);
        int i4 = WakelockPlusApiCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$PZqtkc3H8sB9VzLZP5-nRNG8tV0, reason: not valid java name */
    public static /* synthetic */ Unit m109$r8$lambda$PZqtkc3H8sB9VzLZP5nRNG8tV0(XPCopyableItem xPCopyableItem, Disposable disposable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(xPCopyableItem);
        int i4 = WakelockPlusApiCompanion + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$Onnn47MxzPBtQq3Wsu4TUoqdBwU() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 57 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$KR9lW6__tJ1SqIggEaFQnH4RmyQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$HjQTpNNMCLAvjPnwVytVtItMqG0(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void $r8$lambda$A3bislxJ6rBEOpOJHrYYKJd5BK4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-RWSztvEzmf7DNZpTn4TYfAMGk8, reason: not valid java name */
    public static /* synthetic */ void m108$r8$lambda$RWSztvEzmf7DNZpTn4TYfAMGk8(XPCopyableItem xPCopyableItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPCopyableItem, view);
        if (i3 == 0) {
            int i4 = 2 / 0;
        }
    }
}
