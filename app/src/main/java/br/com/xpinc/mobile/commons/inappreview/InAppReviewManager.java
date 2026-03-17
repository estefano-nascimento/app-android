package br.com.xpinc.mobile.commons.inappreview;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.crypto.tink.util.SecretBytes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/inappreview/InAppReviewManager;", "", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "reviewInfo", "Lcom/google/android/play/core/review/ReviewInfo;", "provideReviewManager", "Lcom/google/android/play/core/review/ReviewManager;", "isAvailable", "", "result", "Lbr/com/xpinc/mobile/commons/inappreview/ResultCallback;", "requestReview", "cacheReviewInfo", "launchReviewFlow", "manager", "noContextOrActivity", "", "inappreview_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class InAppReviewManager {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Activity ColorUtils;
    private ReviewInfo IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i3 | i7;
        int i9 = (~(i2 | i4)) | i3;
        int i10 = ~i2;
        int i11 = (~(i4 | i2 | i3)) | (~(i7 | i10)) | (~((~i3) | i10));
        int i12 = i2 + i3 + i6 + (1609234610 * i5) + (1307081305 * i);
        int i13 = i12 * i12;
        int i14 = (((-490261092) * i2) - 1772093440) + (1576585830 * i3) + (i8 * 1033423461) + ((-2066846922) * i9) + (1033423461 * i11) + (543162368 * i6) + ((-2101346304) * i5) + (23068672 * i) + ((-2103967744) * i13);
        int i15 = (i2 * 273352028) + 245730370 + (i3 * 273352646) + (i8 * 309) + (i9 * (-618)) + (i11 * 309) + (i6 * 273352337) + (i5 * (-770635566)) + (i * (-73506199)) + (i13 * (-2011693056));
        return i14 + ((i15 * i15) * 1080557568) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public InAppReviewManager(Activity activity) {
        this.ColorUtils = activity;
    }

    private final Context IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Activity activity = this.ColorUtils;
            throw null;
        }
        Activity activity2 = this.ColorUtils;
        int i4 = i2 + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return activity2;
        }
        throw null;
    }

    private ReviewManager ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Context contextIsEnabledMessage = IsEnabledMessage();
            Intrinsics.checkNotNull(contextIsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(ReviewManagerFactory.create(contextIsEnabledMessage), "");
            throw null;
        }
        Context contextIsEnabledMessage2 = IsEnabledMessage();
        Intrinsics.checkNotNull(contextIsEnabledMessage2);
        ReviewManager reviewManagerCreate = ReviewManagerFactory.create(contextIsEnabledMessage2);
        Intrinsics.checkNotNullExpressionValue(reviewManagerCreate, "");
        return reviewManagerCreate;
    }

    public final void IsEnabledMessageCompanion(ResultCallback resultCallback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(resultCallback, "");
        if (!ColorUtilsCompanion()) {
            ColorUtils(resultCallback);
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        int i3 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        resultCallback.ColorUtils(false);
        int i5 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final InAppReviewManager inAppReviewManager = (InAppReviewManager) objArr[0];
        final ResultCallback resultCallback = (ResultCallback) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(resultCallback, "");
        if (inAppReviewManager.FlutterError(resultCallback)) {
            int i4 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            throw null;
        }
        final ReviewManager reviewManagerColorUtils = inAppReviewManager.ColorUtils();
        ReviewInfo reviewInfo = inAppReviewManager.IsEnabledMessageCompanion;
        if (reviewInfo != null) {
            IsEnabledMessage(new Object[]{inAppReviewManager, resultCallback, reviewManagerColorUtils, reviewInfo}, SecretBytes.ColorUtils(), -1585626782, 1585626782, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
            return null;
        }
        Task taskRequestReviewFlow = reviewManagerColorUtils.requestReviewFlow();
        Intrinsics.checkNotNullExpressionValue(taskRequestReviewFlow, "");
        taskRequestReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.inappreview.InAppReviewManager$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                InAppReviewManager inAppReviewManager2 = this.ColorUtils;
                if (i7 != 0) {
                    InAppReviewManager.IsEnabledMessageCompanion(inAppReviewManager2, resultCallback, reviewManagerColorUtils, task);
                    return;
                }
                InAppReviewManager.IsEnabledMessageCompanion(inAppReviewManager2, resultCallback, reviewManagerColorUtils, task);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        return null;
    }

    private static final void ColorUtils(InAppReviewManager inAppReviewManager, ResultCallback resultCallback, ReviewManager reviewManager, Task task) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inAppReviewManager, "");
        Intrinsics.checkNotNullParameter(resultCallback, "");
        Intrinsics.checkNotNullParameter(reviewManager, "");
        Intrinsics.checkNotNullParameter(task, "");
        if (!task.isSuccessful()) {
            resultCallback.ColorUtils("InAppReviewError", "In-App Review API unavailable");
            return;
        }
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            ReviewInfo reviewInfo = (ReviewInfo) task.getResult();
            Intrinsics.checkNotNull(reviewInfo);
            IsEnabledMessage(new Object[]{inAppReviewManager, resultCallback, reviewManager, reviewInfo}, SecretBytes.ColorUtils(), -1585626782, 1585626782, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
            return;
        }
        ReviewInfo reviewInfo2 = (ReviewInfo) task.getResult();
        Intrinsics.checkNotNull(reviewInfo2);
        IsEnabledMessage(new Object[]{inAppReviewManager, resultCallback, reviewManager, reviewInfo2}, SecretBytes.ColorUtils(), -1585626782, 1585626782, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
        throw null;
    }

    private final void ColorUtils(final ResultCallback resultCallback) {
        int i = 2 % 2;
        Task taskRequestReviewFlow = ColorUtils().requestReviewFlow();
        Intrinsics.checkNotNullExpressionValue(taskRequestReviewFlow, "");
        taskRequestReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.inappreview.InAppReviewManager$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InAppReviewManager.IsEnabledMessage(this.IsEnabledMessage, resultCallback, task);
                int i5 = IsEnabledMessageCompanion + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(InAppReviewManager inAppReviewManager, ResultCallback resultCallback, Task task) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inAppReviewManager, "");
        Intrinsics.checkNotNullParameter(resultCallback, "");
        Intrinsics.checkNotNullParameter(task, "");
        if (task.isSuccessful()) {
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i2 % 128;
            inAppReviewManager.IsEnabledMessageCompanion = i2 % 2 == 0 ? (ReviewInfo) task.getResult() : (ReviewInfo) task.getResult();
            resultCallback.ColorUtils(true);
            return;
        }
        resultCallback.ColorUtils(false);
        int i3 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void IsEnabledMessage(ResultCallback resultCallback, Task task) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(resultCallback, "");
        Intrinsics.checkNotNullParameter(task, "");
        resultCallback.ColorUtils(true);
        int i4 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InAppReviewManager inAppReviewManager = (InAppReviewManager) objArr[0];
        final ResultCallback resultCallback = (ResultCallback) objArr[1];
        ReviewManager reviewManager = (ReviewManager) objArr[2];
        ReviewInfo reviewInfo = (ReviewInfo) objArr[3];
        int i = 2 % 2;
        Activity activity = inAppReviewManager.ColorUtils;
        Intrinsics.checkNotNull(activity);
        Task taskLaunchReviewFlow = reviewManager.launchReviewFlow(activity, reviewInfo);
        Intrinsics.checkNotNullExpressionValue(taskLaunchReviewFlow, "");
        taskLaunchReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.inappreview.InAppReviewManager$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    InAppReviewManager.FlutterError(resultCallback, task);
                    int i4 = 61 / 0;
                } else {
                    InAppReviewManager.FlutterError(resultCallback, task);
                }
                int i5 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.inappreview.InAppReviewManager.ColorUtilsCompanion
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.inappreview.InAppReviewManager.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L19
            android.content.Context r1 = r4.IsEnabledMessage()
            r3 = 19
            int r3 = r3 / r2
            if (r1 != 0) goto L29
            goto L1f
        L19:
            android.content.Context r1 = r4.IsEnabledMessage()
            if (r1 != 0) goto L29
        L1f:
            int r1 = br.com.xpinc.mobile.commons.inappreview.InAppReviewManager.ColorUtilsCompanion
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.inappreview.InAppReviewManager.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
        L29:
            int r1 = br.com.xpinc.mobile.commons.inappreview.InAppReviewManager.ColorUtilsCompanion
            int r1 = r1 + 55
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.inappreview.InAppReviewManager.IsEnabledMessage = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.inappreview.InAppReviewManager.ColorUtilsCompanion():boolean");
    }

    private final boolean FlutterError(ResultCallback resultCallback) {
        boolean z;
        int i = 2 % 2;
        if (IsEnabledMessage() == null) {
            int i2 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
            resultCallback.ColorUtils("InAppReviewError", "Android context not available");
        } else {
            z = false;
        }
        int i4 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final void IsEnabledMessage(ResultCallback resultCallback) {
        IsEnabledMessage(new Object[]{this, resultCallback}, SecretBytes.ColorUtils(), -732084215, 732084216, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    private final void IsEnabledMessage(ResultCallback resultCallback, ReviewManager reviewManager, ReviewInfo reviewInfo) {
        IsEnabledMessage(new Object[]{this, resultCallback, reviewManager, reviewInfo}, SecretBytes.ColorUtils(), -1585626782, 1585626782, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(InAppReviewManager inAppReviewManager, ResultCallback resultCallback, ReviewManager reviewManager, Task task) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(inAppReviewManager, resultCallback, reviewManager, task);
        int i4 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(InAppReviewManager inAppReviewManager, ResultCallback resultCallback, Task task) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(inAppReviewManager, resultCallback, task);
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        int i5 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(ResultCallback resultCallback, Task task) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(resultCallback, task);
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        int i5 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }
}
