package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageBackgroundVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import com.xpinc.soma.banners.image.SomaBannerImage;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\n\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\r\u0010\u0017R\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/banners/image/SomaBannerImage;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lcom/xpinc/soma/banners/image/SomaBannerImage;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageVO;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageVO;)V", "Landroid/graphics/drawable/Drawable;", "ColorUtils", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageVO;Landroid/graphics/drawable/Drawable;)V", "Lcom/xpinc/soma/banners/image/model/SomaBannerBackgroundResVO;", "FlutterError", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageVO;Landroid/graphics/drawable/Drawable;)Lcom/xpinc/soma/banners/image/model/SomaBannerBackgroundResVO;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageChipVO;", "Lcom/xpinc/soma/banners/image/model/SomaChipResVO;", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageChipVO;)Lcom/xpinc/soma/banners/image/model/SomaChipResVO;", "IsEnabledMessage", "Lcom/xpinc/soma/banners/image/SomaBannerImage;", "()Lcom/xpinc/soma/banners/image/SomaBannerImage;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerImageViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;
    private final IAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaBannerImage ColorUtilsCompanion;

    public static final /* synthetic */ void ColorUtils(SomaBannerImageViewHolder somaBannerImageViewHolder, SomaBannerImageVO somaBannerImageVO, Drawable drawable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        somaBannerImageViewHolder.ColorUtils(somaBannerImageVO, drawable);
        int i4 = WakelockPlusApiCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBannerImageViewHolder(SomaBannerImage somaBannerImage, IAnalytics iAnalytics) {
        super(somaBannerImage);
        Intrinsics.checkNotNullParameter(somaBannerImage, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtilsCompanion = somaBannerImage;
        this.ColorUtils = iAnalytics;
    }

    public final void IsEnabledMessageCompanion(final SomaBannerImageVO p0) {
        String url;
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getBackground();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        SomaBannerImageBackgroundVO background = p0.getBackground();
        if (background != null) {
            url = background.getUrl();
        } else {
            int i3 = WakelockPlusApiCompanion + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            url = null;
        }
        String str = url;
        if (str == null || str.length() == 0) {
            ColorUtils(p0, null);
            return;
        }
        this.ColorUtilsCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
        Target target = new Target() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder$bind$target$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.squareup.picasso.Target
            public final void IsEnabledMessage(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable;
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 51;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                this.ColorUtils.ColorUtils().setCurrentState(StateComponent.State.ColorUtilsCompanion);
                if (bitmap != null) {
                    bitmapDrawable = new BitmapDrawable(this.ColorUtils.ColorUtils().getContext().getResources(), bitmap);
                    int i8 = ColorUtilsCompanion + 69;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                } else {
                    bitmapDrawable = null;
                }
                SomaBannerImageViewHolder.ColorUtils(this.ColorUtils, p0, bitmapDrawable);
                int i10 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
            }

            @Override // com.squareup.picasso.Target
            public final void IsEnabledMessageCompanion(Exception p02, Drawable p1) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                this.ColorUtils.ColorUtils().setCurrentState(StateComponent.State.ColorUtils);
                SomaBannerImageViewHolder.ColorUtils(this.ColorUtils, p0, null);
                int i8 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 47 / 0;
                }
            }

            @Override // com.squareup.picasso.Target
            public final void FlutterError(Drawable p02) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        };
        RequestCreator requestCreatorColorUtils = Picasso.IsEnabledMessage().ColorUtils(url);
        requestCreatorColorUtils.IsEnabledMessage = true;
        requestCreatorColorUtils.IsEnabledMessage(target);
        this.ColorUtilsCompanion.setTag(target);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[PHI: r2
      0x0020: PHI (r2v5 java.lang.String) = (r2v4 java.lang.String), (r2v11 java.lang.String) binds: [B:8:0x001e, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO r16, android.graphics.drawable.Drawable r17) {
        /*
            r15 = this;
            r0 = r15
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.FlutterError
            int r2 = r2 + 103
            int r3 = r2 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.WakelockPlusApiCompanion = r3
            int r2 = r2 % r1
            if (r2 != 0) goto L1a
            java.lang.String r2 = r16.getTitleColor()
            r3 = 97
            int r3 = r3 / 0
            if (r2 == 0) goto L3e
            goto L20
        L1a:
            java.lang.String r2 = r16.getTitleColor()
            if (r2 == 0) goto L3e
        L20:
            com.xpinc.soma.banners.image.SomaBannerImage r3 = r0.ColorUtilsCompanion
            android.content.Context r3 = r3.getContext()
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            java.lang.Integer r2 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.ColorUtils(r3, r2)
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.WakelockPlusApiCompanion
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.FlutterError = r4
            int r3 = r3 % r1
            if (r3 == 0) goto L3f
            r1 = 3
            int r1 = r1 % 5
            goto L3f
        L3e:
            r2 = 0
        L3f:
            r5 = r2
            com.xpinc.soma.banners.image.SomaBannerImage r1 = r0.ColorUtilsCompanion
            java.lang.String r6 = r16.getTitle()
            java.lang.String r8 = r16.getButtonTitle()
            com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO r9 = r15.FlutterError(r16, r17)
            br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageChipVO r2 = r16.getChip()
            com.xpinc.soma.banners.image.model.SomaChipResVO r10 = r15.IsEnabledMessageCompanion(r2)
            com.xpinc.soma.banners.image.model.SomaBannerImageResVO r2 = new com.xpinc.soma.banners.image.model.SomaBannerImageResVO
            r4 = 0
            r7 = 0
            r11 = 0
            r12 = 0
            r13 = 393(0x189, float:5.51E-43)
            r14 = 0
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.setSomaBannerImageResVO(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.ColorUtils(br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO, android.graphics.drawable.Drawable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO FlutterError(br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO r11, android.graphics.drawable.Drawable r12) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageBackgroundVO r1 = r11.getBackground()
            java.lang.String r2 = ""
            if (r1 == 0) goto L31
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.WakelockPlusApiCompanion
            int r3 = r3 + 109
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.FlutterError = r4
            int r3 = r3 % r0
            java.lang.String r1 = r1.getName()
            if (r1 == 0) goto L31
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.WakelockPlusApiCompanion
            int r3 = r3 + 109
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.FlutterError = r4
            int r3 = r3 % r0
            com.xpinc.soma.banners.image.SomaBannerImage r3 = r10.ColorUtilsCompanion
            android.content.Context r3 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            java.lang.Integer r1 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.FlutterError(r3, r1)
            goto L32
        L31:
            r1 = 0
        L32:
            r4 = r1
            br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageBackgroundVO r11 = r11.getBackground()
            r1 = 0
            if (r11 == 0) goto L5d
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.FlutterError
            int r3 = r3 + 43
            int r5 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.WakelockPlusApiCompanion = r5
            int r3 = r3 % r0
            java.lang.String r11 = r11.getBackgroundRadius()
            if (r11 == 0) goto L5d
            com.xpinc.soma.banners.image.SomaBannerImage r3 = r10.ColorUtilsCompanion
            android.content.Context r3 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            java.lang.Integer r11 = br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt.IsEnabledMessage(r3, r11)
            if (r11 == 0) goto L5d
            int r11 = r11.intValue()
            goto L5e
        L5d:
            r11 = r1
        L5e:
            com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO r2 = new com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            r7 = 0
            r8 = 8
            r9 = 0
            r3 = r2
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            int r11 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.FlutterError
            int r11 = r11 + 57
            int r12 = r11 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.WakelockPlusApiCompanion = r12
            int r11 = r11 % r0
            if (r11 != 0) goto L7a
            r11 = 5
            int r11 = r11 / r1
        L7a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.FlutterError(br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO, android.graphics.drawable.Drawable):com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.xpinc.soma.banners.image.model.SomaChipResVO IsEnabledMessageCompanion(br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageChipVO r18) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder.IsEnabledMessageCompanion(br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageChipVO):com.xpinc.soma.banners.image.model.SomaChipResVO");
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageViewHolder;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static SomaBannerImageViewHolder IsEnabledMessageCompanion(ViewGroup p0, IAnalytics p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaBannerImage somaBannerImage = new SomaBannerImage(context, null, 0, 0, 14, null);
            somaBannerImage.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            SomaBannerImageViewHolder somaBannerImageViewHolder = new SomaBannerImageViewHolder(somaBannerImage, p1);
            int i2 = FlutterError + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return somaBannerImageViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final SomaBannerImage ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaBannerImage somaBannerImage = this.ColorUtilsCompanion;
        int i5 = i2 + 119;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaBannerImage;
        }
        throw null;
    }

    public final IAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IAnalytics iAnalytics = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return iAnalytics;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
