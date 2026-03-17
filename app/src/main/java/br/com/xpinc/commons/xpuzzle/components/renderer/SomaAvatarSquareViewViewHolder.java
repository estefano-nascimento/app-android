package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeDataVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeEnumVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import com.appsamurai.storyly.j;
import com.dynatrace.android.callback.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import com.xpinc.soma.avatar.SomaAvatarSquare;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u001b\u0010\u0005\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\b2\u001b\u0010\u0005\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u001b\u0010\u0005\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001c"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/avatar/SomaAvatarSquare;", "p0", "", "p1", "<init>", "(Lcom/xpinc/soma/avatar/SomaAvatarSquare;Ljava/lang/String;)V", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/OnClickListener;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;Lkotlin/jvm/functions/Function1;)V", "", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;", "p2", "ColorUtils", "(IILbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleBounds;)V", "Lcom/squareup/picasso/Target;", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;Lkotlin/jvm/functions/Function1;)Lcom/squareup/picasso/Target;", "IsEnabledMessage", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeEnumVO;)V", "Lcom/xpinc/soma/avatar/SomaAvatarSquare;", "FlutterError", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquareViewViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaAvatarSquare FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i2);
        int i9 = ~(i7 | i5);
        int i10 = i8 | i9;
        int i11 = ~i2;
        int i12 = (~((~i5) | i7 | i2)) | (~(i7 | i11 | i5));
        int i13 = i9 | (~(i11 | i));
        int i14 = i + i2 + i3 + ((-1696018712) * i4) + (2108813197 * i6);
        int i15 = i14 * i14;
        int i16 = ((212195308 * i) - 2121662464) + (1221732374 * i2) + (1009537066 * i10) + (i12 * (-504768533)) + ((-504768533) * i13) + (716963840 * i3) + (39845888 * i4) + (227278848 * i6) + ((-1705377792) * i15);
        int i17 = ((i * 362004572) - 1408384217) + (i2 * 362004174) + (i10 * (-398)) + (i12 * 199) + (i13 * 199) + (i3 * 362004373) + (i4 * (-1290304248)) + (i6 * 155295761) + (i15 * (-60686336));
        return i16 + ((i17 * i17) * (-1680474112)) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    public static final /* synthetic */ void ColorUtilsCompanion(SomaAvatarSquareViewViewHolder somaAvatarSquareViewViewHolder, SomaAvatarSquareItemVO somaAvatarSquareItemVO, Function1 function1) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        somaAvatarSquareViewViewHolder.IsEnabledMessage(somaAvatarSquareItemVO, (Function1<? super SomaAvatarSquareItemVO, Unit>) function1);
        int i4 = FlutterError + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ SomaAvatarSquare IsEnabledMessageCompanion(SomaAvatarSquareViewViewHolder somaAvatarSquareViewViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAvatarSquare somaAvatarSquare = somaAvatarSquareViewViewHolder.FlutterError;
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return somaAvatarSquare;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquareViewViewHolder(SomaAvatarSquare somaAvatarSquare, String str) {
        super(somaAvatarSquare);
        Intrinsics.checkNotNullParameter(somaAvatarSquare, "");
        this.FlutterError = somaAvatarSquare;
        this.ColorUtils = str;
    }

    public final void IsEnabledMessageCompanion(SomaAvatarSquareItemVO p0, Function1<? super SomaAvatarSquareItemVO, Unit> p1) {
        SomaAvatarSquareItemImageTypeEnumVO type;
        int i;
        int i2;
        SomaAvatarSquareItemImageTypeDataVO data;
        int i3 = 2 % 2;
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        String url = null;
        if (i4 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p0.getImageType();
            url.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SomaAvatarSquareItemImageTypeVO imageType = p0.getImageType();
        if (imageType == null || (type = imageType.getType()) == null) {
            type = SomaAvatarSquareItemImageTypeEnumVO.ICON;
        }
        IsEnabledMessage(p0, type);
        SomaAvatarSquareItemImageTypeVO imageType2 = p0.getImageType();
        if (imageType2 == null || (data = imageType2.getData()) == null) {
            i = IsEnabledMessageCompanion + 27;
            i2 = i % 128;
        } else {
            int i5 = FlutterError + 1;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                data.getUrl();
                throw null;
            }
            url = data.getUrl();
            i = IsEnabledMessageCompanion + 117;
            i2 = i % 128;
        }
        FlutterError = i2;
        int i6 = i % 2;
        String str = url;
        if (str != null) {
            int i7 = FlutterError + 9;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            if (str.length() != 0) {
                this.FlutterError.setCurrentState(StateComponent.State.WakelockPlusApi);
                Target targetColorUtilsCompanion = ColorUtilsCompanion(p0, p1);
                RequestCreator requestCreatorColorUtils = Picasso.IsEnabledMessage().ColorUtils(url);
                requestCreatorColorUtils.IsEnabledMessage = true;
                requestCreatorColorUtils.IsEnabledMessage(targetColorUtilsCompanion);
                this.FlutterError.setTag(targetColorUtilsCompanion);
                return;
            }
        }
        IsEnabledMessage(p0, p1);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r10) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private final Target ColorUtilsCompanion(final SomaAvatarSquareItemVO p0, final Function1<? super SomaAvatarSquareItemVO, Unit> p1) {
        int i = 2 % 2;
        Target target = new Target() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder$handleImageTarget$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.squareup.picasso.Target
            public final void IsEnabledMessage(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable;
                int i2 = 2 % 2;
                SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(this.FlutterError).setCurrentState(StateComponent.State.ColorUtilsCompanion);
                if (bitmap != null) {
                    bitmapDrawable = new BitmapDrawable(SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(this.FlutterError).getContext().getResources(), bitmap);
                    int i3 = ColorUtilsCompanion + 115;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                } else {
                    bitmapDrawable = null;
                }
                SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(this.FlutterError).setSomaAvatarSquareImageDrawable(bitmapDrawable);
                SomaAvatarSquareViewViewHolder.ColorUtilsCompanion(this.FlutterError, p0, p1);
                int i5 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // com.squareup.picasso.Target
            public final void IsEnabledMessageCompanion(Exception p02, Drawable p12) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(this.FlutterError).setCurrentState(StateComponent.State.ColorUtils);
                    int i4 = 78 / 0;
                } else {
                    SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(this.FlutterError).setCurrentState(StateComponent.State.ColorUtils);
                }
                int i5 = IsEnabledMessage + 13;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // com.squareup.picasso.Target
            public final void FlutterError(Drawable p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return target;
    }

    private final void IsEnabledMessage(final SomaAvatarSquareItemVO p0, final Function1<? super SomaAvatarSquareItemVO, Unit> p1) {
        String iconColor;
        int i = 2 % 2;
        this.FlutterError.setSomaAvatarSquareText(p0.getTitle());
        this.FlutterError.setSingleLine(false);
        SomaAvatarSquareItemImageTypeVO imageType = p0.getImageType();
        if (imageType != null) {
            int i2 = IsEnabledMessageCompanion + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaAvatarSquareItemImageTypeDataVO data = imageType.getData();
            if (data != null && (iconColor = data.getIconColor()) != null) {
                if (iconColor.length() <= 0) {
                    int i4 = FlutterError + 109;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    iconColor = null;
                }
                if (iconColor != null) {
                    Context context = this.FlutterError.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    Integer numColorUtils = ContextExtKt.ColorUtils(context, iconColor);
                    if (numColorUtils != null) {
                        int i6 = FlutterError + 9;
                        IsEnabledMessageCompanion = i6 % 128;
                        if (i6 % 2 != 0) {
                            int iIntValue = numColorUtils.intValue();
                            SomaAvatarSquare somaAvatarSquare = this.FlutterError;
                            somaAvatarSquare.setSomaAvatarSquareIconColor(Integer.valueOf(ContextCompat.getColor(somaAvatarSquare.getContext(), iIntValue)));
                            throw null;
                        }
                        int iIntValue2 = numColorUtils.intValue();
                        SomaAvatarSquare somaAvatarSquare2 = this.FlutterError;
                        somaAvatarSquare2.setSomaAvatarSquareIconColor(Integer.valueOf(ContextCompat.getColor(somaAvatarSquare2.getContext(), iIntValue2)));
                    }
                }
            }
        }
        this.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 65;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(1908141953, -1908141953, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{p1, p0, view}, j.ColorUtils());
                    int i9 = 88 / 0;
                } else {
                    SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(1908141953, -1908141953, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{p1, p0, view}, j.ColorUtils());
                }
                int i10 = IsEnabledMessageCompanion + 121;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 12 / 0;
                }
            }
        });
    }

    private static final void IsEnabledMessage(Function1 function1, SomaAvatarSquareItemVO somaAvatarSquareItemVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(somaAvatarSquareItemVO, "");
            function1.invoke(somaAvatarSquareItemVO);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(somaAvatarSquareItemVO, "");
        function1.invoke(somaAvatarSquareItemVO);
        int i3 = FlutterError + 81;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(SomaAvatarSquareItemVO p0, SomaAvatarSquareItemImageTypeEnumVO p1) {
        SomaAvatarSquareItemImageTypeDataVO data;
        String icon;
        int i = 2 % 2;
        SomaAvatarSquareItemImageTypeVO imageType = p0.getImageType();
        if (imageType == null || (data = imageType.getData()) == null || (icon = data.getIcon()) == null) {
            return;
        }
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.FlutterError.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Integer numFlutterError = ContextExtKt.FlutterError(context, icon);
        if (p1 != SomaAvatarSquareItemImageTypeEnumVO.ICON) {
            if (numFlutterError != null) {
                this.FlutterError.setSomaAvatarSquareImage(numFlutterError.intValue());
                return;
            }
            return;
        }
        int i4 = IsEnabledMessageCompanion + 117;
        FlutterError = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (numFlutterError != null) {
            this.FlutterError.setSomaAvatarSquareIcon(numFlutterError.intValue());
            int i5 = IsEnabledMessageCompanion + 55;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;", "p1", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewViewHolder;", "ColorUtils", "(Landroid/view/ViewGroup;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder ColorUtils(android.view.ViewGroup r7, br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaAvatarSquareVO r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme r2 = r8.getTheme()
                r3 = 0
                if (r2 == 0) goto L3a
                int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.FlutterError
                int r4 = r4 + 25
                int r5 = r4 % 128
                br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.ColorUtilsCompanion = r5
                int r4 = r4 % r0
                if (r4 == 0) goto L33
                java.lang.Enum r2 = r2.getTheme()
                br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareThemeEnumVO r2 = (br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareThemeEnumVO) r2
                if (r2 == 0) goto L3a
                int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.FlutterError
                int r4 = r4 + 13
                int r5 = r4 % 128
                br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.ColorUtilsCompanion = r5
                int r4 = r4 % r0
                int r2 = r2.getTheme()
                goto L3c
            L33:
                java.lang.Enum r7 = r2.getTheme()
                br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareThemeEnumVO r7 = (br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareThemeEnumVO) r7
                throw r3
            L3a:
                int r2 = br.com.xpinc.commons.xpuzzle.components.R.style.ColorUtilsCompanion
            L3c:
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleTheme r4 = r8.getTheme()
                if (r4 == 0) goto L63
                int r5 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.ColorUtilsCompanion
                int r5 = r5 + 45
                int r6 = r5 % 128
                br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.FlutterError = r6
                int r5 = r5 % r0
                java.lang.Boolean r4 = r4.isInverse()
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                if (r4 == 0) goto L63
                int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.ColorUtilsCompanion
                int r4 = r4 + 53
                int r5 = r4 % 128
                br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.FlutterError = r5
                int r4 = r4 % r0
                int r0 = br.com.xpinc.commons.xpuzzle.components.R.style.IsEnabledMessage
                goto L65
            L63:
                int r0 = br.com.xpinc.commons.xpuzzle.components.R.style.ColorUtils
            L65:
                android.content.Context r7 = r7.getContext()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
                com.xpinc.soma.avatar.SomaAvatarSquare r1 = new com.xpinc.soma.avatar.SomaAvatarSquare
                r1.<init>(r7, r3, r0, r2)
                br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder r7 = new br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder
                java.lang.String r8 = r8.getSpaceItems()
                r7.<init>(r1, r8)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder.Companion.ColorUtils(android.view.ViewGroup, br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaAvatarSquareVO):br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        SomaAvatarSquareItemVO somaAvatarSquareItemVO = (SomaAvatarSquareItemVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, somaAvatarSquareItemVO, view);
        int i4 = IsEnabledMessageCompanion + 5;
        FlutterError = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(int p0, int p1, XPuzzleBounds p2) {
        IsEnabledMessageCompanion(1479071345, -1479071344, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), p2}, j.ColorUtils());
    }

    private static /* synthetic */ void IsEnabledMessage(Function1 function1, SomaAvatarSquareItemVO somaAvatarSquareItemVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(function1, somaAvatarSquareItemVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtilsCompanion + 63;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 76 / 0;
        }
    }
}
