package br.com.xpinc.stock.analysis.watchlist.list.presentation.customview;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding;
import br.com.xpinc.stock.commons.extensions.AnimationExtensionsKt;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.extensions.SpringAnimationType;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.internal.location.zzct;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001-B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u0012\u0010%\u001a\u00020#2\b\b\u0002\u0010\u0018\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020#H\u0002J\b\u0010(\u001a\u00020#H\u0014J\u0006\u0010)\u001a\u00020#J\u0006\u0010*\u001a\u00020#J\u000e\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006."}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/OptionPreviewWithButtonView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lbr/com/xpinc/stock/analysis/databinding/ViewOptionPreviewWithButtonBinding;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/OptionPreviewWithButtonView$OptionPreviewListener;", "getListener", "()Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/OptionPreviewWithButtonView$OptionPreviewListener;", "setListener", "(Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/OptionPreviewWithButtonView$OptionPreviewListener;)V", "needStop", "", "isLoading", "arrowDrawable", "Landroid/graphics/drawable/AnimatedVectorDrawable;", "lineDrawable", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "value", "", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "name", "getName", "setName", "showLoading", "", "removeLoading", "initRotationAnimation", "", "initCloseAnimation", "onDetachedFromWindow", "showSwitchWatchList", "hideSwitchWatchList", "changeWatchListIcon", "withButtons", "OptionPreviewListener", "analysis_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionPreviewWithButtonView extends LinearLayout {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private AnimatedVectorDrawable ColorUtils;
    private ViewOptionPreviewWithButtonBinding ColorUtilsCompanion;
    private AnimatedVectorDrawable FlutterError;
    private final CompositeDisposable IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private boolean WakelockPlusApi;
    private OptionPreviewListener listener;
    private String name;
    private String title;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/OptionPreviewWithButtonView$OptionPreviewListener;", "", "", "IsEnabledMessage", "()V", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OptionPreviewListener {
        void FlutterError();

        void IsEnabledMessage();

        void IsEnabledMessageCompanion();
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~((~i) | i2);
        int i11 = i9 | i10 | (~(i2 | i3));
        int i12 = (~(i3 | i)) | (~(i7 | i));
        int i13 = i8 | i10;
        int i14 = i + i2 + i5 + (793188503 * i4) + (2090109681 * i6);
        int i15 = i14 * i14;
        int i16 = (837707615 * i) + 1286602752 + ((-1676358574) * i2) + (i11 * (-838022063)) + (1676044126 * i12) + ((-838022063) * i13) + ((-838336512) * i5) + (1186463744 * i4) + (1166540800 * i6) + ((-1956446208) * i15);
        int i17 = ((i * 1389925299) - 652765764) + (i2 * 1389927018) + (i11 * 573) + (i12 * (-1146)) + (i13 * 573) + (i5 * 1389926445) + (i4 * (-1551828341)) + (i6 * (-2047638435)) + (i15 * 1214709760);
        int i18 = i16 + (i17 * i17 * 445972480);
        if (i18 == 1) {
            return ColorUtils(objArr);
        }
        if (i18 != 2) {
            return i18 != 3 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
        }
        OptionPreviewWithButtonView optionPreviewWithButtonView = (OptionPreviewWithButtonView) objArr[0];
        int i19 = 2 % 2;
        int i20 = Messages_gKt + 51;
        ToggleMessage = i20 % 128;
        int i21 = i20 % 2;
        AppCompatImageView appCompatImageView = optionPreviewWithButtonView.ColorUtilsCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        KotlinExtensionsKt.ColorUtilsCompanion(appCompatImageView);
        int i22 = ToggleMessage + 3;
        Messages_gKt = i22 % 128;
        int i23 = i22 % 2;
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionPreviewWithButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = new CompositeDisposable();
        this.title = "";
        this.name = "";
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.ColorUtilsCompanion = ViewOptionPreviewWithButtonBinding.IsEnabledMessage((LayoutInflater) systemService, this);
        Drawable drawableFlutterError = ContextExtensionKt.FlutterError(context, R.drawable.IsEnabledMessageCompanion);
        Intrinsics.checkNotNull(drawableFlutterError, "");
        this.FlutterError = (AnimatedVectorDrawable) drawableFlutterError;
        Drawable drawableFlutterError2 = ContextExtensionKt.FlutterError(context, R.drawable.ColorUtils);
        Intrinsics.checkNotNull(drawableFlutterError2, "");
        this.ColorUtils = (AnimatedVectorDrawable) drawableFlutterError2;
        this.ColorUtilsCompanion.IsEnabledMessage.setImageDrawable(this.FlutterError);
        AnimatedVectorDrawable animatedVectorDrawable = this.FlutterError;
        Intrinsics.checkNotNull(animatedVectorDrawable, "");
        animatedVectorDrawable.reset();
        this.ColorUtilsCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                OptionPreviewWithButtonView.ColorUtils(this.ColorUtilsCompanion, view);
                if (i3 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtilsCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = ColorUtils + 11;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                OptionPreviewWithButtonView.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                int i4 = IsEnabledMessageCompanion + 81;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = FlutterError + 119;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                OptionPreviewWithButtonView.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                int i4 = ColorUtilsCompanion + 57;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r1
      0x002b: PHI (r1v6 com.xpinc.soma.typography.SomaTextView) = (r1v5 com.xpinc.soma.typography.SomaTextView), (r1v9 com.xpinc.soma.typography.SomaTextView) binds: [B:8:0x0029, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTitle(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.ToggleMessage
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r4.title = r5
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding r1 = r4.ColorUtilsCompanion
            com.xpinc.soma.typography.SomaTextView r1 = r1.ColorUtilsCompanion
            r2 = 20
            int r2 = r2 / 0
            if (r1 == 0) goto L39
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r4.title = r5
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding r1 = r4.ColorUtilsCompanion
            com.xpinc.soma.typography.SomaTextView r1 = r1.ColorUtilsCompanion
            if (r1 == 0) goto L39
        L2b:
            int r2 = br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.ToggleMessage
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.Messages_gKt = r3
            int r2 = r2 % r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r1.setText(r5)
        L39:
            int r5 = br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.ToggleMessage
            int r5 = r5 + 39
            int r1 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.Messages_gKt = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.setTitle(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037 A[PHI: r1
      0x0037: PHI (r1v8 com.google.android.material.chip.Chip) = (r1v7 com.google.android.material.chip.Chip), (r1v13 com.google.android.material.chip.Chip) binds: [B:8:0x0035, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setName(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.ToggleMessage
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r3.name = r4
            r1 = r3
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            androidx.transition.TransitionManager.ColorUtils(r1)
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding r1 = r3.ColorUtilsCompanion
            com.google.android.material.chip.Chip r1 = r1.FlutterError
            r2 = 20
            int r2 = r2 / 0
            if (r1 == 0) goto L3c
            goto L37
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r3.name = r4
            r1 = r3
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            androidx.transition.TransitionManager.ColorUtils(r1)
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding r1 = r3.ColorUtilsCompanion
            com.google.android.material.chip.Chip r1 = r1.FlutterError
            if (r1 == 0) goto L3c
        L37:
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.setText(r4)
        L3c:
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.ToggleMessage
            int r4 = r4 + 3
            int r1 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.Messages_gKt = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L4b
            r4 = 97
            int r4 = r4 / 0
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.setName(java.lang.String):void");
    }

    private static final void IsEnabledMessage(OptionPreviewWithButtonView optionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
            OptionPreviewListener optionPreviewListener = optionPreviewWithButtonView.listener;
            throw null;
        }
        Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
        OptionPreviewListener optionPreviewListener2 = optionPreviewWithButtonView.listener;
        if (optionPreviewListener2 != null) {
            optionPreviewListener2.IsEnabledMessage();
        }
        int i3 = Messages_gKt + 91;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtilsCompanion(OptionPreviewWithButtonView optionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
            OptionPreviewListener optionPreviewListener = optionPreviewWithButtonView.listener;
            throw null;
        }
        Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
        OptionPreviewListener optionPreviewListener2 = optionPreviewWithButtonView.listener;
        if (optionPreviewListener2 != null) {
            optionPreviewListener2.FlutterError();
        }
        int i3 = ToggleMessage + 117;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        OptionPreviewListener optionPreviewListener;
        OptionPreviewWithButtonView optionPreviewWithButtonView = (OptionPreviewWithButtonView) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
            optionPreviewListener = optionPreviewWithButtonView.listener;
            int i3 = 90 / 0;
            if (optionPreviewListener == null) {
                return null;
            }
        } else {
            Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
            optionPreviewListener = optionPreviewWithButtonView.listener;
            if (optionPreviewListener == null) {
                return null;
            }
        }
        optionPreviewListener.IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 9;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[PHI: r0
      0x0048: PHI (r0v5 android.graphics.drawable.AnimatedVectorDrawable) = (r0v4 android.graphics.drawable.AnimatedVectorDrawable), (r0v10 android.graphics.drawable.AnimatedVectorDrawable) binds: [B:15:0x0046, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.ToggleMessage
            int r2 = r1 + 55
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.Messages_gKt = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L17
            boolean r2 = r5.IsEnabledMessageCompanion
            r4 = 44
            int r4 = r4 / r3
            if (r2 != 0) goto L64
            goto L1b
        L17:
            boolean r2 = r5.IsEnabledMessageCompanion
            if (r2 != 0) goto L64
        L1b:
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.Messages_gKt = r2
            int r1 = r1 % r0
            r0 = 1
            if (r1 == 0) goto L37
            r5.IsEnabledMessageCompanion = r0
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding r0 = r5.ColorUtilsCompanion
            android.widget.ImageView r0 = r0.IsEnabledMessage
            android.graphics.drawable.AnimatedVectorDrawable r1 = r5.FlutterError
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            r0.setImageDrawable(r1)
            android.graphics.drawable.AnimatedVectorDrawable r0 = r5.FlutterError
            if (r0 == 0) goto L4b
            goto L48
        L37:
            r5.IsEnabledMessageCompanion = r0
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding r0 = r5.ColorUtilsCompanion
            android.widget.ImageView r0 = r0.IsEnabledMessage
            android.graphics.drawable.AnimatedVectorDrawable r1 = r5.FlutterError
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            r0.setImageDrawable(r1)
            android.graphics.drawable.AnimatedVectorDrawable r0 = r5.FlutterError
            if (r0 == 0) goto L4b
        L48:
            r0.start()
        L4b:
            android.graphics.drawable.AnimatedVectorDrawable r0 = r5.ColorUtils
            if (r0 == 0) goto L52
            r0.reset()
        L52:
            r5.WakelockPlusApi = r3
            io.reactivex.disposables.CompositeDisposable r0 = r5.IsEnabledMessage
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView$$ExternalSyntheticLambda4 r1 = new br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView$$ExternalSyntheticLambda4
            r1.<init>()
            r2 = 200(0xc8, double:9.9E-322)
            io.reactivex.disposables.Disposable r1 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.FlutterError(r5, r2, r1)
            r0.ColorUtilsCompanion(r1)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.FlutterError():void");
    }

    private static final Unit ToggleMessageCompanion(OptionPreviewWithButtonView optionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
            IsEnabledMessageCompanion(optionPreviewWithButtonView);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
        IsEnabledMessageCompanion(optionPreviewWithButtonView);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 31;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(OptionPreviewWithButtonView optionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        optionPreviewWithButtonView.ColorUtilsCompanion(0.0f);
        int i4 = Messages_gKt + 1;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
    }

    private final void ColorUtilsCompanion(float f) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ImageView imageView = this.ColorUtilsCompanion.IsEnabledMessage;
            throw null;
        }
        ImageView imageView2 = this.ColorUtilsCompanion.IsEnabledMessage;
        if (imageView2 != null) {
            AnimationExtensionsKt.FlutterError(imageView2, f + 360.0f, SpringAnimationType.FlutterError, new DynamicAnimation.OnAnimationEndListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f2, float f3) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 25;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    OptionPreviewWithButtonView.ColorUtils(this.FlutterError, f2);
                    if (i5 != 0) {
                        int i6 = 68 / 0;
                    }
                }
            });
            int i3 = Messages_gKt + 1;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static final void ColorUtilsCompanion(OptionPreviewWithButtonView optionPreviewWithButtonView, float f) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(optionPreviewWithButtonView, "");
        if (!optionPreviewWithButtonView.WakelockPlusApi) {
            optionPreviewWithButtonView.ColorUtilsCompanion(f);
            return;
        }
        int i4 = ToggleMessage + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        optionPreviewWithButtonView.IsEnabledMessageCompanion();
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessageCompanion) {
            this.IsEnabledMessageCompanion = false;
            AnimatedVectorDrawable animatedVectorDrawable = this.ColorUtils;
            if (animatedVectorDrawable != null) {
                animatedVectorDrawable.reset();
            }
            this.ColorUtilsCompanion.IsEnabledMessage.setImageDrawable(this.ColorUtils);
            AnimatedVectorDrawable animatedVectorDrawable2 = this.ColorUtils;
            if (animatedVectorDrawable2 != null) {
                animatedVectorDrawable2.start();
                int i4 = ToggleMessage + 87;
                Messages_gKt = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 5 / 2;
                }
            }
            AnimatedVectorDrawable animatedVectorDrawable3 = this.FlutterError;
            if (animatedVectorDrawable3 != null) {
                animatedVectorDrawable3.reset();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDetachedFromWindow();
        this.IsEnabledMessage.ColorUtilsCompanion();
        int i4 = Messages_gKt + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        OptionPreviewWithButtonView optionPreviewWithButtonView = (OptionPreviewWithButtonView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            AppCompatImageView appCompatImageView = optionPreviewWithButtonView.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) appCompatImageView);
            obj.hashCode();
            throw null;
        }
        AppCompatImageView appCompatImageView2 = optionPreviewWithButtonView.ColorUtilsCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) appCompatImageView2);
        int i3 = Messages_gKt + 103;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final void FlutterError(boolean z) {
        int i = 2 % 2;
        if (!z) {
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            appCompatImageView.setImageDrawable(ContextExtensionKt.FlutterError(context, R.drawable.ToggleMessageCompanion));
            return;
        }
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            appCompatImageView2.setImageDrawable(ContextExtensionKt.FlutterError(context2, R.drawable.ToggleMessage));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AppCompatImageView appCompatImageView3 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        appCompatImageView3.setImageDrawable(ContextExtensionKt.FlutterError(context3, R.drawable.ToggleMessage));
        int i3 = Messages_gKt + 93;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        OptionPreviewWithButtonView optionPreviewWithButtonView = (OptionPreviewWithButtonView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(optionPreviewWithButtonView);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            ColorUtilsCompanion(optionPreviewWithButtonView);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 55;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void ColorUtils() {
        FlutterError(1195322106, -1195322104, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this});
    }

    public final void setListener(OptionPreviewListener optionPreviewListener) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.listener = optionPreviewListener;
        int i5 = i3 + 115;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApi = true;
        int i5 = i3 + 95;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ColorUtilsCompanion() {
        FlutterError(1995127054, -1995127053, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this});
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 19;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 109;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 71;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final OptionPreviewListener getListener() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.listener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ToggleMessage(OptionPreviewWithButtonView optionPreviewWithButtonView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(1537012297, -1537012297, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{optionPreviewWithButtonView});
            Callback.onClick_exit();
            int i4 = Messages_gKt + 113;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void FlutterError(OptionPreviewWithButtonView optionPreviewWithButtonView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(optionPreviewWithButtonView);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(optionPreviewWithButtonView);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 119;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final void FlutterError(OptionPreviewWithButtonView optionPreviewWithButtonView) {
        FlutterError(1537012297, -1537012297, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{optionPreviewWithButtonView});
    }

    public static /* synthetic */ void ColorUtils(OptionPreviewWithButtonView optionPreviewWithButtonView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(optionPreviewWithButtonView, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 23;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(OptionPreviewWithButtonView optionPreviewWithButtonView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(optionPreviewWithButtonView);
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ void ColorUtils(OptionPreviewWithButtonView optionPreviewWithButtonView, float f) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(optionPreviewWithButtonView, f);
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 111;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(OptionPreviewWithButtonView optionPreviewWithButtonView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(optionPreviewWithButtonView, view);
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(OptionPreviewWithButtonView optionPreviewWithButtonView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(-280514259, 280514262, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{optionPreviewWithButtonView, view});
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FlutterError(-280514259, 280514262, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{optionPreviewWithButtonView, view});
        int i3 = Messages_gKt + 91;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 92 / 0;
        }
    }
}
