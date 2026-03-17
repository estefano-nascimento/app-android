package br.com.xp.dynamic.component;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPDynamicCard;
import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.dynamic.data.model.CardVO;
import br.com.xp.dynamic.databinding.ViewActionSwipeBinding;
import br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBinding;
import br.com.xp.dynamic.domain.ActionCardControl;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.daimajia.swipe.SwipeLayout;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u000b\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicCard;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "swipe", "()V", "onDetachedFromWindow", "Lbr/com/xp/dynamic/databinding/ViewDynamicCardSwipeBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicCardSwipeBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicCardSwipeBinding;", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicCard extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ViewDynamicCardSwipeBinding binding;
    private final CompositeDisposable compositeDisposable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicCard(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.WakelockPlusApiCompanioncodec2, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingIsEnabledMessageCompanion, "");
        ViewDynamicCardSwipeBinding viewDynamicCardSwipeBinding = (ViewDynamicCardSwipeBinding) viewDataBindingIsEnabledMessageCompanion;
        this.binding = viewDynamicCardSwipeBinding;
        this.compositeDisposable = new CompositeDisposable();
        viewDynamicCardSwipeBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setDragEdges(new SwipeLayout.DragEdge[0]);
        viewDynamicCardSwipeBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setSwipeEnabled(false);
    }

    private static final Unit swipe$lambda$0(XPDynamicCard xPDynamicCard) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDynamicCard, "");
            xPDynamicCard.binding.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion();
            unit = Unit.INSTANCE;
            int i3 = 3 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xPDynamicCard, "");
            xPDynamicCard.binding.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion();
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void swipe() {
        int i = 2 % 2;
        this.compositeDisposable.ColorUtilsCompanion(KotlinExtensionsKt.runWithDelay$default(this, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, null, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicCard$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM138$r8$lambda$q07yZZ7esHy4WTPP4UvrO99GHs = XPDynamicCard.m138$r8$lambda$q07yZZ7esHy4WTPP4UvrO99GHs(this.f$0);
                int i5 = ColorUtilsCompanion + 105;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitM138$r8$lambda$q07yZZ7esHy4WTPP4UvrO99GHs;
            }
        }, 2, null));
        this.compositeDisposable.ColorUtilsCompanion(KotlinExtensionsKt.runWithDelay$default(this, 4000L, null, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicCard$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM137$r8$lambda$1aX_gF3tljpgNMbfy0EWTqeiww = XPDynamicCard.m137$r8$lambda$1aX_gF3tljpgNMbfy0EWTqeiww(this.f$0);
                int i5 = ColorUtilsCompanion + 123;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitM137$r8$lambda$1aX_gF3tljpgNMbfy0EWTqeiww;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, 2, null));
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit swipe$lambda$1(XPDynamicCard xPDynamicCard) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicCard, "");
        xPDynamicCard.binding.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
        int i4 = ColorUtilsCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0012J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u001b\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicCard$Companion;", "", "<init>", "()V", "Lcom/daimajia/swipe/SwipeLayout;", "swipe", "Lbr/com/xp/dynamic/domain/ActionCardControl;", "actionCardControl", "Lbr/com/xp/dynamic/data/model/CardVO;", "cardVO", "", "setActions", "(Lcom/daimajia/swipe/SwipeLayout;Lbr/com/xp/dynamic/domain/ActionCardControl;Lbr/com/xp/dynamic/data/model/CardVO;)V", "Landroid/widget/TextView;", "textView", "", "header", "setTextViewHeader", "(Landroid/widget/TextView;Ljava/lang/String;)V", "footer", "setTextViewFooter", "Landroid/view/View;", Promotion.ACTION_VIEW, "iconName", "showFavoriteContent", "(Landroid/view/View;Ljava/lang/String;)V", TtmlNode.ATTR_TTS_COLOR, "setTintRiskIndicator"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        private static final void setActions$lambda$2$lambda$1(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 21;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(cardVO, "");
                Intrinsics.checkNotNullParameter(buttonVO, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(cardVO, "");
            Intrinsics.checkNotNullParameter(buttonVO, "");
            if (actionCardControl != null) {
                actionCardControl.onCardActionSelected(cardVO, buttonVO);
                int i3 = FlutterError + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        private static final void setActions$lambda$5$lambda$4(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(cardVO, "");
                Intrinsics.checkNotNullParameter(buttonVO, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(cardVO, "");
            Intrinsics.checkNotNullParameter(buttonVO, "");
            if (actionCardControl != null) {
                actionCardControl.onCardActionSelected(cardVO, buttonVO);
            }
            int i3 = ColorUtils + 71;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }

        @BindingAdapter(requireAll = true, value = {"actionCardControl", "cardVo"})
        @JvmStatic
        public final void setActions(SwipeLayout swipe, final ActionCardControl actionCardControl, final CardVO cardVO) {
            List<ButtonVO> rigthActions;
            Iterator it;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(swipe, "");
            Intrinsics.checkNotNullParameter(cardVO, "");
            List<ButtonVO> rigthActions2 = cardVO.getRigthActions();
            if (rigthActions2 != null) {
                for (final ButtonVO buttonVO : rigthActions2) {
                    Context context = swipe.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    ViewActionSwipeBinding viewActionSwipeBinding = (ViewActionSwipeBinding) ContextExtensionKt.IsEnabledMessageCompanion(context, R.layout.ToggleMessageCompanion, swipe, false);
                    viewActionSwipeBinding.ColorUtilsCompanion(buttonVO);
                    viewActionSwipeBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicCard$Companion$$ExternalSyntheticLambda0
                        private static int ColorUtilsCompanion = 1;
                        private static int IsEnabledMessage;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i2 = 2 % 2;
                            int i3 = IsEnabledMessage + 107;
                            ColorUtilsCompanion = i3 % 128;
                            if (i3 % 2 == 0) {
                                XPDynamicCard.Companion.$r8$lambda$QEUVyGSu7WmsHHALe9Kf40kEfGc(actionCardControl, cardVO, buttonVO, view);
                                int i4 = 47 / 0;
                            } else {
                                XPDynamicCard.Companion.$r8$lambda$QEUVyGSu7WmsHHALe9Kf40kEfGc(actionCardControl, cardVO, buttonVO, view);
                            }
                            int i5 = IsEnabledMessage + 109;
                            ColorUtilsCompanion = i5 % 128;
                            int i6 = i5 % 2;
                        }
                    });
                    swipe.addView(viewActionSwipeBinding.getRoot(), 0);
                }
            }
            List<ButtonVO> leftActions = cardVO.getLeftActions();
            if (leftActions != null) {
                int i2 = ColorUtils + 119;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    it = leftActions.iterator();
                    int i3 = 20 / 0;
                } else {
                    it = leftActions.iterator();
                }
                while (it.hasNext()) {
                    final ButtonVO buttonVO2 = (ButtonVO) it.next();
                    Context context2 = swipe.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    ViewActionSwipeBinding viewActionSwipeBinding2 = (ViewActionSwipeBinding) ContextExtensionKt.IsEnabledMessageCompanion(context2, R.layout.ToggleMessageCompanion, swipe, false);
                    viewActionSwipeBinding2.ColorUtilsCompanion(buttonVO2);
                    viewActionSwipeBinding2.getRoot().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.component.XPDynamicCard$Companion$$ExternalSyntheticLambda1
                        private static int FlutterError = 1;
                        private static int IsEnabledMessageCompanion;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i4 = 2 % 2;
                            int i5 = FlutterError + 9;
                            IsEnabledMessageCompanion = i5 % 128;
                            if (i5 % 2 != 0) {
                                XPDynamicCard.Companion.$r8$lambda$O9HVNFhFakIdMgJDDe3rR1RBKg0(actionCardControl, cardVO, buttonVO2, view);
                                Object obj = null;
                                obj.hashCode();
                                throw null;
                            }
                            XPDynamicCard.Companion.$r8$lambda$O9HVNFhFakIdMgJDDe3rR1RBKg0(actionCardControl, cardVO, buttonVO2, view);
                            int i6 = IsEnabledMessageCompanion + 121;
                            FlutterError = i6 % 128;
                            int i7 = i6 % 2;
                        }
                    });
                    swipe.addView(viewActionSwipeBinding2.getRoot(), 0);
                }
            }
            List<ButtonVO> leftActions2 = cardVO.getLeftActions();
            if (leftActions2 != null) {
                int i4 = ColorUtils + 95;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                if (!leftActions2.isEmpty() && (rigthActions = cardVO.getRigthActions()) != null) {
                    int i6 = FlutterError + 95;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    if (!rigthActions.isEmpty()) {
                        int i8 = FlutterError + 63;
                        ColorUtils = i8 % 128;
                        int i9 = i8 % 2;
                        swipe.setDragEdges(SwipeLayout.DragEdge.Left, SwipeLayout.DragEdge.Right);
                        swipe.setSwipeEnabled(true);
                        return;
                    }
                }
            }
            if (cardVO.getLeftActions() != null) {
                int i10 = ColorUtils + 57;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                if (!r10.isEmpty()) {
                    swipe.setDragEdges(SwipeLayout.DragEdge.Left);
                    swipe.setSwipeEnabled(true);
                    swipe.setRightSwipeEnabled(false);
                    return;
                }
            }
            List<ButtonVO> rigthActions3 = cardVO.getRigthActions();
            if (rigthActions3 == null || rigthActions3.isEmpty()) {
                return;
            }
            swipe.setDragEdges(SwipeLayout.DragEdge.Right);
            swipe.setSwipeEnabled(true);
            swipe.setLeftSwipeEnabled(false);
        }

        @BindingAdapter({"textViewHeader"})
        @JvmStatic
        public final void setTextViewHeader(TextView textView, String header) {
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(textView, "");
            Intrinsics.checkNotNullParameter(header, "");
            String str = header;
            if (StringsKt.isBlank(str)) {
                int i4 = FlutterError + 81;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            textView.setText(str);
            int i6 = FlutterError + 117;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 54 / 0;
            }
        }

        @BindingAdapter({"textViewFooter"})
        @JvmStatic
        public final void setTextViewFooter(TextView textView, String footer) {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(textView, "");
                Intrinsics.checkNotNullParameter(footer, "");
                StringsKt.isBlank(footer);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(textView, "");
            Intrinsics.checkNotNullParameter(footer, "");
            String str = footer;
            if (!StringsKt.isBlank(str)) {
                textView.setVisibility(0);
                textView.setText(str);
            } else {
                int i3 = FlutterError + 15;
                ColorUtils = i3 % 128;
                textView.setVisibility(i3 % 2 == 0 ? 107 : 8);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0023 A[PHI: r5
          0x0023: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:26:0x0021, B:23:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        @androidx.databinding.BindingAdapter({"showFavoriteContent"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void showFavoriteContent(android.view.View r4, java.lang.String r5) {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.dynamic.component.XPDynamicCard.Companion.ColorUtils
                int r1 = r1 + 65
                int r2 = r1 % 128
                br.com.xp.dynamic.component.XPDynamicCard.Companion.FlutterError = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 == 0) goto L1c
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                r1 = 16
                int r1 = r1 / 0
                if (r5 == 0) goto L36
                goto L23
            L1c:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                if (r5 == 0) goto L36
            L23:
                int r1 = br.com.xp.dynamic.component.XPDynamicCard.Companion.FlutterError
                int r1 = r1 + 3
                int r2 = r1 % 128
                br.com.xp.dynamic.component.XPDynamicCard.Companion.ColorUtils = r2
                int r1 = r1 % r0
                int r5 = r5.length()
                if (r5 == 0) goto L36
                br.com.xp.shared.extensions.KotlinExtensionsKt.ToggleMessageCompanion(r4)
                return
            L36:
                br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtils(r4)
                int r4 = br.com.xp.dynamic.component.XPDynamicCard.Companion.ColorUtils
                int r4 = r4 + 117
                int r5 = r4 % 128
                br.com.xp.dynamic.component.XPDynamicCard.Companion.FlutterError = r5
                int r4 = r4 % r0
                if (r4 == 0) goto L48
                r4 = 50
                int r4 = r4 / 0
            L48:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicCard.Companion.showFavoriteContent(android.view.View, java.lang.String):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x001f  */
        @androidx.databinding.BindingAdapter({"tintRiskIndicator"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void setTintRiskIndicator(android.view.View r5, java.lang.String r6) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.dynamic.component.XPDynamicCard.Companion.ColorUtils
                int r1 = r1 + 69
                int r2 = r1 % 128
                br.com.xp.dynamic.component.XPDynamicCard.Companion.FlutterError = r2
                int r1 = r1 % r0
                r2 = 0
                java.lang.String r3 = ""
                if (r1 == 0) goto L1a
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                r1 = 27
                int r1 = r1 / r2
                if (r6 == 0) goto L58
                goto L1f
            L1a:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                if (r6 == 0) goto L58
            L1f:
                r1 = r6
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                r1 = r1 ^ 1
                r3 = 0
                if (r1 != 0) goto L2c
                r6 = r3
            L2c:
                if (r6 == 0) goto L58
                int r1 = br.com.xp.dynamic.component.XPDynamicCard.Companion.ColorUtils
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xp.dynamic.component.XPDynamicCard.Companion.FlutterError = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L50
                int r6 = android.graphics.Color.parseColor(r6)
                r5.setBackgroundColor(r6)
                int r5 = br.com.xp.dynamic.component.XPDynamicCard.Companion.FlutterError
                int r5 = r5 + 21
                int r6 = r5 % 128
                br.com.xp.dynamic.component.XPDynamicCard.Companion.ColorUtils = r6
                int r5 = r5 % r0
                if (r5 == 0) goto L4c
                return
            L4c:
                r3.hashCode()
                throw r3
            L50:
                int r6 = android.graphics.Color.parseColor(r6)
                r5.setBackgroundColor(r6)
                throw r3
            L58:
                r6 = r4
                br.com.xp.dynamic.component.XPDynamicCard$Companion r6 = (br.com.xp.dynamic.component.XPDynamicCard.Companion) r6
                r5.setBackgroundColor(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicCard.Companion.setTintRiskIndicator(android.view.View, java.lang.String):void");
        }

        /* JADX WARN: Finally extract failed */
        /* JADX INFO: renamed from: instrumented$1$setActions$-Lcom-daimajia-swipe-SwipeLayout-Lbr-com-xp-dynamic-domain-ActionCardControl-Lbr-com-xp-dynamic-data-model-CardVO--V */
        private static /* synthetic */ void m140x75596aef(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    setActions$lambda$5$lambda$4(actionCardControl, cardVO, buttonVO, view);
                    Callback.onClick_exit();
                    throw null;
                }
                setActions$lambda$5$lambda$4(actionCardControl, cardVO, buttonVO, view);
                Callback.onClick_exit();
                int i4 = FlutterError + 65;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 9 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        /* JADX INFO: renamed from: instrumented$0$setActions$-Lcom-daimajia-swipe-SwipeLayout-Lbr-com-xp-dynamic-domain-ActionCardControl-Lbr-com-xp-dynamic-data-model-CardVO--V */
        private static /* synthetic */ void m139x919a7aee(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 != 0) {
                    setActions$lambda$2$lambda$1(actionCardControl, cardVO, buttonVO, view);
                    Callback.onClick_exit();
                    int i4 = 36 / 0;
                } else {
                    setActions$lambda$2$lambda$1(actionCardControl, cardVO, buttonVO, view);
                    Callback.onClick_exit();
                }
                int i5 = FlutterError + 31;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void $r8$lambda$QEUVyGSu7WmsHHALe9Kf40kEfGc(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            m139x919a7aee(actionCardControl, cardVO, buttonVO, view);
            if (i3 != 0) {
                int i4 = 18 / 0;
            }
        }

        public static /* synthetic */ void $r8$lambda$O9HVNFhFakIdMgJDDe3rR1RBKg0(ActionCardControl actionCardControl, CardVO cardVO, ButtonVO buttonVO, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            m140x75596aef(actionCardControl, cardVO, buttonVO, view);
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = ColorUtils + 25;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    public final ViewDynamicCardSwipeBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ViewDynamicCardSwipeBinding viewDynamicCardSwipeBinding = this.binding;
        int i4 = i3 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return viewDynamicCardSwipeBinding;
    }

    @BindingAdapter({"showFavoriteContent"})
    @JvmStatic
    public static final void showFavoriteContent(View view, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.showFavoriteContent(view, str);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"tintRiskIndicator"})
    @JvmStatic
    public static final void setTintRiskIndicator(View view, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setTintRiskIndicator(view, str);
        int i4 = ColorUtils + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"textViewHeader"})
    @JvmStatic
    public static final void setTextViewHeader(TextView textView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.setTextViewHeader(textView, str);
            obj.hashCode();
            throw null;
        }
        INSTANCE.setTextViewHeader(textView, str);
        int i3 = ColorUtilsCompanion + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"textViewFooter"})
    @JvmStatic
    public static final void setTextViewFooter(TextView textView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setTextViewFooter(textView, str);
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
    }

    @BindingAdapter(requireAll = true, value = {"actionCardControl", "cardVo"})
    @JvmStatic
    public static final void setActions(SwipeLayout swipeLayout, ActionCardControl actionCardControl, CardVO cardVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setActions(swipeLayout, actionCardControl, cardVO);
        int i4 = ColorUtilsCompanion + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 111;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$q07yZZ7esHy4WTPP4-UvrO99GHs */
    public static /* synthetic */ Unit m138$r8$lambda$q07yZZ7esHy4WTPP4UvrO99GHs(XPDynamicCard xPDynamicCard) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return swipe$lambda$0(xPDynamicCard);
        }
        swipe$lambda$0(xPDynamicCard);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$1aX_gF3-tljpgNMbfy0EWTqeiww */
    public static /* synthetic */ Unit m137$r8$lambda$1aX_gF3tljpgNMbfy0EWTqeiww(XPDynamicCard xPDynamicCard) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitSwipe$lambda$1 = swipe$lambda$1(xPDynamicCard);
        int i4 = ColorUtils + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return unitSwipe$lambda$1;
    }
}
