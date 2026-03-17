package androidx.compose.foundation;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00148\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001c\u001a\u00020\u00198\u0006@\u0007X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "Landroidx/compose/foundation/BaseAndroidExternalSurfaceState;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lkotlinx/coroutines/CoroutineScope;", "p0", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Landroid/graphics/SurfaceTexture;", "", "p1", "p2", "", "onSurfaceTextureAvailable", "(Landroid/graphics/SurfaceTexture;II)V", "", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", "Landroid/graphics/Matrix;", "ColorUtils", "Landroid/graphics/Matrix;", "FlutterError", "()Landroid/graphics/Matrix;", "Landroidx/compose/ui/unit/IntSize;", "IsEnabledMessageCompanion", "J", "IsEnabledMessage", "Landroid/view/Surface;", "ColorUtilsCompanion", "Landroid/view/Surface;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AndroidEmbeddedExternalSurfaceState extends BaseAndroidExternalSurfaceState implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Matrix FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Surface ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    long IsEnabledMessage;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture p0) {
    }

    public AndroidEmbeddedExternalSurfaceState(CoroutineScope coroutineScope) {
        super(coroutineScope);
        IntSize.Companion companion = IntSize.INSTANCE;
        this.IsEnabledMessage = IntSize.Companion.IsEnabledMessage();
        this.FlutterError = new Matrix();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture p0, int p1, int p2) {
        long j = this.IsEnabledMessage;
        IntSize.Companion companion = IntSize.INSTANCE;
        if (!IntSize.IsEnabledMessageCompanion(j, IntSize.Companion.IsEnabledMessage())) {
            p1 = IntSize.ColorUtilsCompanion(this.IsEnabledMessage);
            p2 = IntSize.IsEnabledMessageCompanion(this.IsEnabledMessage);
            p0.setDefaultBufferSize(p1, p2);
        }
        Surface surface = new Surface(p0);
        this.ColorUtils = surface;
        FlutterError(surface, p1, p2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture p0, int p1, int p2) {
        long j = this.IsEnabledMessage;
        IntSize.Companion companion = IntSize.INSTANCE;
        if (!IntSize.IsEnabledMessageCompanion(j, IntSize.Companion.IsEnabledMessage())) {
            p1 = IntSize.ColorUtilsCompanion(this.IsEnabledMessage);
            p2 = IntSize.IsEnabledMessageCompanion(this.IsEnabledMessage);
            p0.setDefaultBufferSize(p1, p2);
        }
        Surface surface = this.ColorUtils;
        Intrinsics.checkNotNull(surface);
        IsEnabledMessage(surface, p1, p2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture p0) {
        Surface surface = this.ColorUtils;
        Intrinsics.checkNotNull(surface);
        IsEnabledMessageCompanion(surface);
        this.ColorUtils = null;
        return true;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Matrix getFlutterError() {
        return this.FlutterError;
    }
}
