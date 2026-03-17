package androidx.view.result;

import androidx.view.result.contract.ActivityResultContracts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0007@AX\u0086\f¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/activity/result/PickVisualMediaRequest;", "", "<init>", "()V", "Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$VisualMediaType;", "IsEnabledMessage", "Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$VisualMediaType;", "ColorUtilsCompanion", "Builder"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PickVisualMediaRequest {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public ActivityResultContracts.PickVisualMedia.VisualMediaType ColorUtilsCompanion = ActivityResultContracts.PickVisualMedia.ImageAndVideo.INSTANCE;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/activity/result/PickVisualMediaRequest$Builder;", "", "<init>", "()V", "Landroidx/activity/result/PickVisualMediaRequest;", "ColorUtilsCompanion", "()Landroidx/activity/result/PickVisualMediaRequest;", "Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$VisualMediaType;", "IsEnabledMessageCompanion", "Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$VisualMediaType;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public ActivityResultContracts.PickVisualMedia.VisualMediaType ColorUtils = ActivityResultContracts.PickVisualMedia.ImageAndVideo.INSTANCE;

        public final PickVisualMediaRequest ColorUtilsCompanion() {
            PickVisualMediaRequest pickVisualMediaRequest = new PickVisualMediaRequest();
            ActivityResultContracts.PickVisualMedia.VisualMediaType visualMediaType = this.ColorUtils;
            Intrinsics.checkNotNullParameter(visualMediaType, "");
            pickVisualMediaRequest.ColorUtilsCompanion = visualMediaType;
            return pickVisualMediaRequest;
        }
    }
}
