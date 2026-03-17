package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ContentInfoCompat {
    private final Compat IsEnabledMessage;

    interface BuilderCompat {
        void ColorUtilsCompanion(int i);

        ContentInfoCompat FlutterError();

        void FlutterError(Bundle bundle);

        void IsEnabledMessageCompanion(Uri uri);
    }

    interface Compat {
        int FlutterError();

        ClipData IsEnabledMessage();

        int IsEnabledMessageCompanion();

        ContentInfo ka_();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Source {
    }

    static String IsEnabledMessage(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    static String FlutterError(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    ContentInfoCompat(Compat compat) {
        this.IsEnabledMessage = compat;
    }

    public static ContentInfoCompat jW_(ContentInfo contentInfo) {
        return new ContentInfoCompat(new Compat31Impl(contentInfo));
    }

    public final ContentInfo jX_() {
        return HalfKt$$ExternalSyntheticApiModelOutline0.jm_(Objects.requireNonNull(this.IsEnabledMessage.ka_()));
    }

    public final String toString() {
        return this.IsEnabledMessage.toString();
    }

    public final ClipData IsEnabledMessage() {
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage.FlutterError();
    }

    public final int ColorUtils() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class Api31Impl {
        private Api31Impl() {
        }
    }

    static final class CompatImpl implements Compat {
        private final int ColorUtils;
        private final Uri ColorUtilsCompanion;
        private final Bundle FlutterError;
        private final ClipData IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final ContentInfo ka_() {
            return null;
        }

        CompatImpl(BuilderCompatImpl builderCompatImpl) {
            this.IsEnabledMessage = (ClipData) Preconditions.IsEnabledMessage(builderCompatImpl.IsEnabledMessage);
            this.IsEnabledMessageCompanion = Preconditions.IsEnabledMessageCompanion(builderCompatImpl.ColorUtils, 5, "source");
            this.ColorUtils = Preconditions.ColorUtilsCompanion(builderCompatImpl.ColorUtilsCompanion);
            this.ColorUtilsCompanion = builderCompatImpl.IsEnabledMessageCompanion;
            this.FlutterError = builderCompatImpl.FlutterError;
        }

        public final String toString() {
            String string;
            StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
            sb.append(this.IsEnabledMessage.getDescription());
            sb.append(", source=");
            sb.append(ContentInfoCompat.IsEnabledMessage(this.IsEnabledMessageCompanion));
            sb.append(", flags=");
            sb.append(ContentInfoCompat.FlutterError(this.ColorUtils));
            if (this.ColorUtilsCompanion == null) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder(", hasLinkUri(");
                sb2.append(this.ColorUtilsCompanion.toString().length());
                sb2.append(")");
                string = sb2.toString();
            }
            sb.append(string);
            sb.append(this.FlutterError != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final int FlutterError() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final int IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final ClipData IsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    static final class Compat31Impl implements Compat {
        private final ContentInfo ColorUtils;

        Compat31Impl(ContentInfo contentInfo) {
            this.ColorUtils = HalfKt$$ExternalSyntheticApiModelOutline0.jm_(Preconditions.IsEnabledMessage(contentInfo));
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final ClipData IsEnabledMessage() {
            return this.ColorUtils.getClip();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final int FlutterError() {
            return this.ColorUtils.getSource();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final int IsEnabledMessageCompanion() {
            return this.ColorUtils.getFlags();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ContentInfoCompat{");
            sb.append(this.ColorUtils);
            sb.append("}");
            return sb.toString();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public final ContentInfo ka_() {
            return this.ColorUtils;
        }
    }

    public static final class Builder {
        private final BuilderCompat ColorUtilsCompanion;

        public Builder(ClipData clipData, int i) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.ColorUtilsCompanion = new BuilderCompat31Impl(clipData, i);
            } else {
                this.ColorUtilsCompanion = new BuilderCompatImpl(clipData, i);
            }
        }

        public final Builder IsEnabledMessageCompanion(int i) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(i);
            return this;
        }

        public final Builder FlutterError(Uri uri) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(uri);
            return this;
        }

        public final Builder IsEnabledMessageCompanion(Bundle bundle) {
            this.ColorUtilsCompanion.FlutterError(bundle);
            return this;
        }

        public final ContentInfoCompat IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion.FlutterError();
        }
    }

    static final class BuilderCompatImpl implements BuilderCompat {
        int ColorUtils;
        int ColorUtilsCompanion;
        Bundle FlutterError;
        ClipData IsEnabledMessage;
        Uri IsEnabledMessageCompanion;

        BuilderCompatImpl(ClipData clipData, int i) {
            this.IsEnabledMessage = clipData;
            this.ColorUtils = i;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final ContentInfoCompat FlutterError() {
            return new ContentInfoCompat(new CompatImpl(this));
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final void IsEnabledMessageCompanion(Uri uri) {
            this.IsEnabledMessageCompanion = uri;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final void ColorUtilsCompanion(int i) {
            this.ColorUtilsCompanion = i;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final void FlutterError(Bundle bundle) {
            this.FlutterError = bundle;
        }
    }

    static final class BuilderCompat31Impl implements BuilderCompat {
        private final ContentInfo.Builder ColorUtils;

        BuilderCompat31Impl(ClipData clipData, int i) {
            this.ColorUtils = HalfKt$$ExternalSyntheticApiModelOutline0.ji_(clipData, i);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final void ColorUtilsCompanion(int i) {
            this.ColorUtils.setFlags(i);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final void IsEnabledMessageCompanion(Uri uri) {
            this.ColorUtils.setLinkUri(uri);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final void FlutterError(Bundle bundle) {
            this.ColorUtils.setExtras(bundle);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public final ContentInfoCompat FlutterError() {
            return new ContentInfoCompat(new Compat31Impl(this.ColorUtils.build()));
        }
    }
}
