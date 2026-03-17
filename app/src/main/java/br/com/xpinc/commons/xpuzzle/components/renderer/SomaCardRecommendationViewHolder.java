package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.R;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.list.util.transform.CircleTransform;
import com.dynatrace.android.callback.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import com.xpinc.soma.cards.SomaCardRecommendation;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u001b\u0010\u0005\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J4\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\b2\u001b\u0010\u0005\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J4\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u001b\u0010\u0005\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cards/SomaCardRecommendation;", "p0", "", "p1", "<init>", "(Lcom/xpinc/soma/cards/SomaCardRecommendation;Ljava/lang/String;)V", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationItemVO;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationItemOnClickListener;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationItemVO;Lkotlin/jvm/functions/Function1;)V", "", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "p2", "(IILbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;)V", "Lcom/squareup/picasso/Target;", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationItemVO;Lkotlin/jvm/functions/Function1;)Lcom/squareup/picasso/Target;", "IsEnabledMessage", "Lcom/xpinc/soma/cards/SomaCardRecommendation;", "FlutterError", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardRecommendationViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaCardRecommendation IsEnabledMessageCompanion;
    private final String FlutterError;

    public static final /* synthetic */ SomaCardRecommendation ColorUtils(SomaCardRecommendationViewHolder somaCardRecommendationViewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaCardRecommendation somaCardRecommendation = somaCardRecommendationViewHolder.IsEnabledMessageCompanion;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaCardRecommendation;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(SomaCardRecommendationViewHolder somaCardRecommendationViewHolder, SomaCardRecommendationItemVO somaCardRecommendationItemVO, Function1 function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        somaCardRecommendationViewHolder.IsEnabledMessage(somaCardRecommendationItemVO, function1);
        int i4 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardRecommendationViewHolder(SomaCardRecommendation somaCardRecommendation, String str) {
        super(somaCardRecommendation);
        Intrinsics.checkNotNullParameter(somaCardRecommendation, "");
        this.IsEnabledMessageCompanion = somaCardRecommendation;
        this.FlutterError = str;
    }

    public final void IsEnabledMessageCompanion(SomaCardRecommendationItemVO p0, Function1<? super SomaCardRecommendationItemVO, Unit> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String leftImageURL = p0.getLeftImageURL();
        String str = leftImageURL;
        if (str != null) {
            int i4 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if (str.length() != 0) {
                this.IsEnabledMessageCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
                Target targetColorUtilsCompanion = ColorUtilsCompanion(p0, p1);
                Context context = this.IsEnabledMessageCompanion.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                int iFlutterError = (int) ExtentionsKt.FlutterError(ContextExtensionKt.IsEnabledMessage(context, R.dimen.ColorUtilsCompanion));
                RequestCreator requestCreatorColorUtils = Picasso.IsEnabledMessage().ColorUtils(leftImageURL);
                requestCreatorColorUtils.ColorUtils.IsEnabledMessage(iFlutterError, iFlutterError);
                requestCreatorColorUtils.IsEnabledMessage = true;
                requestCreatorColorUtils.ColorUtils.IsEnabledMessageCompanion(new CircleTransform());
                requestCreatorColorUtils.IsEnabledMessage(targetColorUtilsCompanion);
                this.IsEnabledMessageCompanion.setTag(targetColorUtilsCompanion);
                int i6 = IsEnabledMessageCompanion + 41;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return;
            }
        }
        IsEnabledMessage(p0, p1);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(int r9, int r10, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds r11) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessageCompanion(int, int, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds):void");
    }

    private final Target ColorUtilsCompanion(final SomaCardRecommendationItemVO p0, final Function1<? super SomaCardRecommendationItemVO, Unit> p1) {
        int i = 2 % 2;
        Target target = new Target() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder$handleImageTarget$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // com.squareup.picasso.Target
            public final void IsEnabledMessage(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SomaCardRecommendationViewHolder.ColorUtils(this.ColorUtils).setCurrentState(StateComponent.State.ColorUtilsCompanion);
                if (bitmap != null) {
                    bitmapDrawable = new BitmapDrawable(SomaCardRecommendationViewHolder.ColorUtils(this.ColorUtils).getContext().getResources(), bitmap);
                } else {
                    int i5 = ColorUtilsCompanion + 109;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    bitmapDrawable = null;
                }
                SomaCardRecommendationViewHolder.ColorUtils(this.ColorUtils).setTintIconEnabled(Boolean.FALSE);
                SomaCardRecommendationViewHolder.ColorUtils(this.ColorUtils).setIconDrawable(bitmapDrawable);
                SomaCardRecommendationViewHolder.ColorUtilsCompanion(this.ColorUtils, p0, p1);
            }

            @Override // com.squareup.picasso.Target
            public final void IsEnabledMessageCompanion(Exception p02, Drawable p12) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SomaCardRecommendationViewHolder.ColorUtils(this.ColorUtils).setCurrentState(StateComponent.State.ColorUtils);
                int i5 = FlutterError + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // com.squareup.picasso.Target
            public final void FlutterError(Drawable p02) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 71;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }
        };
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return target;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(final br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO r7, final kotlin.jvm.functions.Function1<? super br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO, kotlin.Unit> r8) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessage
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            com.xpinc.soma.cards.SomaCardRecommendation r1 = r6.IsEnabledMessageCompanion
            java.lang.String r2 = r7.getTitle()
            r1.setTitle(r2)
            com.xpinc.soma.cards.SomaCardRecommendation r1 = r6.IsEnabledMessageCompanion
            java.lang.String r2 = r7.getDescription()
            r1.setDescription(r2)
            com.xpinc.soma.cards.SomaCardRecommendation r1 = r6.IsEnabledMessageCompanion
            java.lang.String r2 = r7.getCaption()
            r1.setCaption(r2)
            java.lang.String r1 = r7.getLeftImageName()
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L5c
            com.xpinc.soma.cards.SomaCardRecommendation r4 = r6.IsEnabledMessageCompanion
            android.content.Context r4 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            java.lang.Integer r1 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.FlutterError(r4, r1)
            if (r1 == 0) goto L5c
            r4 = r1
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 != 0) goto L49
            r1 = r3
        L49:
            if (r1 == 0) goto L5c
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            com.xpinc.soma.cards.SomaCardRecommendation r4 = r6.IsEnabledMessageCompanion
            android.content.Context r4 = r4.getContext()
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r4, r1)
            goto L5d
        L5c:
            r1 = r3
        L5d:
            if (r1 == 0) goto L64
            com.xpinc.soma.cards.SomaCardRecommendation r4 = r6.IsEnabledMessageCompanion
            r4.setIconDrawable(r1)
        L64:
            com.xpinc.soma.cards.SomaCardRecommendation r1 = r6.IsEnabledMessageCompanion
            java.lang.String r4 = r7.getRightIconName()
            if (r4 == 0) goto La9
            com.xpinc.soma.cards.SomaCardRecommendation r5 = r6.IsEnabledMessageCompanion
            android.content.Context r5 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            java.lang.Integer r2 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.FlutterError(r5, r4)
            if (r2 == 0) goto La9
            int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessageCompanion
            int r4 = r4 + 1
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessage = r5
            int r4 = r4 % r0
            r4 = r2
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 != 0) goto L8e
            r2 = r3
        L8e:
            if (r2 == 0) goto La9
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessageCompanion
            int r3 = r3 + 17
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessage = r4
            int r3 = r3 % r0
            java.lang.Number r2 = (java.lang.Number) r2
            int r0 = r2.intValue()
            com.xpinc.soma.cards.SomaCardRecommendation r2 = r6.IsEnabledMessageCompanion
            android.content.Context r2 = r2.getContext()
            android.graphics.drawable.Drawable r3 = androidx.core.content.ContextCompat.getDrawable(r2, r0)
        La9:
            r1.setRightIconDrawable(r3)
            com.xpinc.soma.cards.SomaCardRecommendation r0 = r6.IsEnabledMessageCompanion
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder$$ExternalSyntheticLambda0
            r1.<init>()
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder.IsEnabledMessage(br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO, kotlin.jvm.functions.Function1):void");
    }

    private static final void ColorUtilsCompanion(Function1 function1, SomaCardRecommendationItemVO somaCardRecommendationItemVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(somaCardRecommendationItemVO, "");
        function1.invoke(somaCardRecommendationItemVO);
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;", "p1", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewHolder;", "IsEnabledMessage", "(Landroid/view/ViewGroup;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static SomaCardRecommendationViewHolder IsEnabledMessage(ViewGroup p0, CollectionSomaCardRecommendationVO p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaCardRecommendationViewHolder somaCardRecommendationViewHolder = new SomaCardRecommendationViewHolder(new SomaCardRecommendation(context, null, 0, 0, 14, null), p1.getSpaceItems());
            int i2 = IsEnabledMessage + 3;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return somaCardRecommendationViewHolder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ void ColorUtils(Function1 function1, SomaCardRecommendationItemVO somaCardRecommendationItemVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(function1, somaCardRecommendationItemVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtils + 125;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, SomaCardRecommendationItemVO somaCardRecommendationItemVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, somaCardRecommendationItemVO, view);
        int i4 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }
}
