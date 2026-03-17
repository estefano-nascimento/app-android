package io.flutter.plugins.googlemaps;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileProvider;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes10.dex */
class TileProviderController implements TileProvider {
    private static final String TAG = "TileProviderController";
    protected final Handler handler = new Handler(Looper.getMainLooper());
    protected final MethodChannel methodChannel;
    protected final String tileOverlayId;

    TileProviderController(MethodChannel methodChannel, String str) {
        this.tileOverlayId = str;
        this.methodChannel = methodChannel;
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    public Tile getTile(int i, int i2, int i3) {
        return new Worker(i, i2, i3).getTile();
    }

    final class Worker implements MethodChannel.Result {
        private final CountDownLatch countDownLatch = new CountDownLatch(1);
        private Map<String, ?> result;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f261x;
        private final int y;
        private final int zoom;

        Worker(int i, int i2, int i3) {
            this.f261x = i;
            this.y = i2;
            this.zoom = i3;
        }

        final Tile getTile() {
            TileProviderController.this.handler.post(new Runnable() { // from class: io.flutter.plugins.googlemaps.TileProviderController$Worker$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1394xd966c09e();
                }
            });
            try {
                this.countDownLatch.await();
                try {
                    return Convert.interpretTile(this.result);
                } catch (Exception unused) {
                    return TileProvider.NO_TILE;
                }
            } catch (InterruptedException unused2) {
                Integer.valueOf(this.f261x);
                Integer.valueOf(this.y);
                Integer.valueOf(this.zoom);
                return TileProvider.NO_TILE;
            }
        }

        /* JADX INFO: renamed from: lambda$getTile$0$io-flutter-plugins-googlemaps-TileProviderController$Worker, reason: not valid java name */
        final /* synthetic */ void m1394xd966c09e() {
            TileProviderController.this.methodChannel.invokeMethod("tileOverlay#getTile", Convert.tileOverlayArgumentsToJson(TileProviderController.this.tileOverlayId, this.f261x, this.y, this.zoom), this);
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void success(Object obj) {
            this.result = (Map) obj;
            this.countDownLatch.countDown();
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void error(String str, String str2, Object obj) {
            this.result = null;
            this.countDownLatch.countDown();
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void notImplemented() {
            this.result = null;
            this.countDownLatch.countDown();
        }
    }
}
