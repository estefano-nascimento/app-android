package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class InputContentInfoCompat {
    private final InputContentInfoCompatImpl IsEnabledMessage;

    interface InputContentInfoCompatImpl {
        Uri ColorUtils();

        Object ColorUtilsCompanion();

        void FlutterError();

        ClipDescription IsEnabledMessage();

        Uri IsEnabledMessageCompanion();
    }

    static final class InputContentInfoCompatBaseImpl implements InputContentInfoCompatImpl {
        private final ClipDescription ColorUtils;
        private final Uri ColorUtilsCompanion;
        private final Uri IsEnabledMessageCompanion;

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final Object ColorUtilsCompanion() {
            return null;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final void FlutterError() {
        }

        InputContentInfoCompatBaseImpl(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.IsEnabledMessageCompanion = uri;
            this.ColorUtils = clipDescription;
            this.ColorUtilsCompanion = uri2;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final Uri IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final ClipDescription IsEnabledMessage() {
            return this.ColorUtils;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final Uri ColorUtils() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static final class InputContentInfoCompatApi25Impl implements InputContentInfoCompatImpl {
        final InputContentInfo ColorUtilsCompanion;

        InputContentInfoCompatApi25Impl(Object obj) {
            this.ColorUtilsCompanion = (InputContentInfo) obj;
        }

        InputContentInfoCompatApi25Impl(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.ColorUtilsCompanion = new InputContentInfo(uri, clipDescription, uri2);
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final Uri ColorUtils() {
            return this.ColorUtilsCompanion.getContentUri();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final ClipDescription IsEnabledMessage() {
            return this.ColorUtilsCompanion.getDescription();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final Uri IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion.getLinkUri();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final void FlutterError() {
            this.ColorUtilsCompanion.requestPermission();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public final Object ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public InputContentInfoCompat(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.IsEnabledMessage = new InputContentInfoCompatApi25Impl(uri, clipDescription, uri2);
        } else {
            this.IsEnabledMessage = new InputContentInfoCompatBaseImpl(uri, clipDescription, uri2);
        }
    }

    private InputContentInfoCompat(InputContentInfoCompatImpl inputContentInfoCompatImpl) {
        this.IsEnabledMessage = inputContentInfoCompatImpl;
    }

    public final Uri ColorUtilsCompanion() {
        return this.IsEnabledMessage.ColorUtils();
    }

    public final ClipDescription FlutterError() {
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    public final Uri IsEnabledMessage() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    public static InputContentInfoCompat ColorUtils(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new InputContentInfoCompat(new InputContentInfoCompatApi25Impl(obj));
        }
        return null;
    }

    public final Object ColorUtils() {
        return this.IsEnabledMessage.ColorUtilsCompanion();
    }

    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessage.FlutterError();
    }
}
