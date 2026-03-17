package com.xpinc.soma.avatar;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "", "<init>", "()V", "ImageAcronym", "ImageDrawable", "ImageBitmap", "ImageSource", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageAcronym;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageBitmap;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageDrawable;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaAvatarCircleVO {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageAcronym;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "Ljava/lang/Integer;", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ImageAcronym extends SomaAvatarCircleVO {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final Integer IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final Integer ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final String FlutterError;

        public /* synthetic */ ImageAcronym(String str, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ImageAcronym(String str, Integer num, Integer num2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
            this.ColorUtilsCompanion = num;
            this.IsEnabledMessageCompanion = num2;
        }

        public final String toString() {
            String str = this.FlutterError;
            Integer num = this.ColorUtilsCompanion;
            Integer num2 = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ImageAcronym(FlutterError=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(num);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(num2);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = this.FlutterError.hashCode();
            Integer num = this.ColorUtilsCompanion;
            int iHashCode2 = num == null ? 0 : num.hashCode();
            Integer num2 = this.IsEnabledMessageCompanion;
            return (((iHashCode * 31) + iHashCode2) * 31) + (num2 != null ? num2.hashCode() : 0);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ImageAcronym)) {
                return false;
            }
            ImageAcronym imageAcronym = (ImageAcronym) p0;
            return Intrinsics.areEqual(this.FlutterError, imageAcronym.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, imageAcronym.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, imageAcronym.IsEnabledMessageCompanion);
        }

        public ImageAcronym() {
            this(null, null, null, 7, null);
        }
    }

    private SomaAvatarCircleVO() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageSource;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ImageSource extends SomaAvatarCircleVO {
        final int FlutterError;

        public ImageSource(int i) {
            super(null);
            this.FlutterError = i;
        }

        public final String toString() {
            int i = this.FlutterError;
            StringBuilder sb = new StringBuilder("ImageSource(FlutterError=");
            sb.append(i);
            sb.append(")");
            return sb.toString();
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof ImageSource) && this.FlutterError == ((ImageSource) p0).FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\r8\u0007¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageBitmap;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroid/graphics/Bitmap;", "IsEnabledMessageCompanion", "Landroid/graphics/Bitmap;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ImageBitmap extends SomaAvatarCircleVO {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final Bitmap ColorUtils;

        public final String toString() {
            Bitmap bitmap = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ImageBitmap(ColorUtils=");
            sb.append(bitmap);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            return this.ColorUtils.hashCode();
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof ImageBitmap) && Intrinsics.areEqual(this.ColorUtils, ((ImageBitmap) p0).ColorUtils);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\r8\u0007¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarCircleVO$ImageDrawable;", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroid/graphics/drawable/Drawable;", "ColorUtilsCompanion", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ImageDrawable extends SomaAvatarCircleVO {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final Drawable IsEnabledMessageCompanion;

        public final String toString() {
            Drawable drawable = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ImageDrawable(IsEnabledMessageCompanion=");
            sb.append(drawable);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode();
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof ImageDrawable) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((ImageDrawable) p0).IsEnabledMessageCompanion);
        }
    }

    public /* synthetic */ SomaAvatarCircleVO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
