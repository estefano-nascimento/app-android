package androidx.compose.ui.platform.coreshims;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ContentCaptureSessionCompat {
    private final View FlutterError;
    private final Object IsEnabledMessage;

    public static ContentCaptureSessionCompat gm_(ContentCaptureSession contentCaptureSession, View view) {
        return new ContentCaptureSessionCompat(contentCaptureSession, view);
    }

    private ContentCaptureSessionCompat(ContentCaptureSession contentCaptureSession, View view) {
        this.IsEnabledMessage = contentCaptureSession;
        this.FlutterError = view;
    }

    public AutofillId gn_(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return Api29Impl.gq_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), ((AutofillIdCompat) Objects.requireNonNull(ViewCompatShims.ColorUtils(this.FlutterError))).gl_(), j);
        }
        return null;
    }

    public ViewStructureCompat go_(AutofillId autofillId, long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return ViewStructureCompat.IsEnabledMessageCompanion(Api29Impl.gs_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), autofillId, j));
        }
        return null;
    }

    public void FlutterError(List<ViewStructure> list) {
        if (Build.VERSION.SDK_INT >= 34) {
            Api34Impl.gw_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), list);
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ViewStructure viewStructureGr_ = Api29Impl.gr_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), this.FlutterError);
            Api23Impl.ColorUtils(viewStructureGr_).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            Api29Impl.gt_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), viewStructureGr_);
            for (int i = 0; i < list.size(); i++) {
                Api29Impl.gt_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), list.get(i));
            }
            ViewStructure viewStructureGr_2 = Api29Impl.gr_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), this.FlutterError);
            Api23Impl.ColorUtils(viewStructureGr_2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            Api29Impl.gt_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), viewStructureGr_2);
        }
    }

    public void IsEnabledMessage(long[] jArr) {
        if (Build.VERSION.SDK_INT >= 34) {
            Api29Impl.gv_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), ((AutofillIdCompat) Objects.requireNonNull(ViewCompatShims.ColorUtils(this.FlutterError))).gl_(), jArr);
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ViewStructure viewStructureGr_ = Api29Impl.gr_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), this.FlutterError);
            Api23Impl.ColorUtils(viewStructureGr_).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            Api29Impl.gt_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), viewStructureGr_);
            Api29Impl.gv_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), ((AutofillIdCompat) Objects.requireNonNull(ViewCompatShims.ColorUtils(this.FlutterError))).gl_(), jArr);
            ViewStructure viewStructureGr_2 = Api29Impl.gr_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), this.FlutterError);
            Api23Impl.ColorUtils(viewStructureGr_2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            Api29Impl.gt_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), viewStructureGr_2);
        }
    }

    public void gp_(AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.gu_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gZ_(this.IsEnabledMessage), autofillId, charSequence);
        }
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        static void gw_(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static void gv_(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }

        static void gt_(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        static ViewStructure gr_(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        static ViewStructure gs_(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j);
        }

        static AutofillId gq_(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newAutofillId(autofillId, j);
        }

        public static void gu_(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static Bundle ColorUtils(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }
}
