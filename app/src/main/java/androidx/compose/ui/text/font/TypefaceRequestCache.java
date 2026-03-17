package androidx.compose.ui.text.font;

import androidx.compose.runtime.State;
import androidx.compose.ui.text.caches.LruCache;
import androidx.compose.ui.text.platform.Synchronization_jvmKt;
import androidx.compose.ui.text.platform.SynchronizedObject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceRequestCache;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/TypefaceRequest;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/TypefaceResult;", "", "p1", "Landroidx/compose/runtime/State;", "FlutterError", "(Landroidx/compose/ui/text/font/TypefaceRequest;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/State;", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "ColorUtils", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "()Landroidx/compose/ui/text/platform/SynchronizedObject;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/caches/LruCache;", "Landroidx/compose/ui/text/caches/LruCache;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TypefaceRequestCache {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final SynchronizedObject ColorUtilsCompanion = Synchronization_jvmKt.IsEnabledMessage();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final LruCache<TypefaceRequest, TypefaceResult> FlutterError = new LruCache<>(16);

    public final State<Object> FlutterError(final TypefaceRequest p0, Function1<? super Function1<? super TypefaceResult, Unit>, ? extends TypefaceResult> p1) {
        synchronized (this.ColorUtilsCompanion) {
            TypefaceResult typefaceResultIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0);
            if (typefaceResultIsEnabledMessage != null) {
                if (typefaceResultIsEnabledMessage.getFlutterError()) {
                    return typefaceResultIsEnabledMessage;
                }
                this.FlutterError.ColorUtils(p0);
            }
            try {
                TypefaceResult typefaceResultInvoke = p1.invoke(new Function1<TypefaceResult, Unit>() { // from class: androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(TypefaceResult typefaceResult) {
                        ColorUtilsCompanion(typefaceResult);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(TypefaceResult typefaceResult) {
                        SynchronizedObject colorUtilsCompanion = this.FlutterError.getColorUtilsCompanion();
                        TypefaceRequestCache typefaceRequestCache = this.FlutterError;
                        TypefaceRequest typefaceRequest = p0;
                        synchronized (colorUtilsCompanion) {
                            if (typefaceResult.getFlutterError()) {
                                typefaceRequestCache.FlutterError.ColorUtils(typefaceRequest, typefaceResult);
                            } else {
                                typefaceRequestCache.FlutterError.ColorUtils(typefaceRequest);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
                synchronized (this.ColorUtilsCompanion) {
                    if (this.FlutterError.IsEnabledMessage(p0) == null && typefaceResultInvoke.getFlutterError()) {
                        this.FlutterError.ColorUtils(p0, typefaceResultInvoke);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                return typefaceResultInvoke;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final SynchronizedObject getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
