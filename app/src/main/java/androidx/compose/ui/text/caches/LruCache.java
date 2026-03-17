package androidx.compose.ui.text.caches;

import androidx.compose.ui.text.platform.Synchronization_jvmKt;
import androidx.compose.ui.text.platform.SynchronizedObject;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R$\u0010\b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0013j\b\u0012\u0004\u0012\u00028\u0000`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R0\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0017j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001a\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R$\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u0011\u0010 "}, d2 = {"Landroidx/compose/ui/text/caches/LruCache;", "K", "V", "", "", "p0", "<init>", "(I)V", "IsEnabledMessage", "(Ljava/lang/Object;)Ljava/lang/Object;", "p1", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "I", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/IsEnabledMessageCompanion;", "FlutterError", "Ljava/util/LinkedHashSet;", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;", "Messages_gKt", "ToggleMessage", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "ToggleMessageCompanion", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "WakelockPlusApiCompanion", "()I", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class LruCache<K, V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final HashMap<K, V> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final LinkedHashSet<K> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SynchronizedObject Messages_gKt = Synchronization_jvmKt.IsEnabledMessage();

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int WakelockPlusApi;

    public LruCache(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = new HashMap<>(0, 0.75f);
        this.IsEnabledMessage = new LinkedHashSet<>();
    }

    public final V ColorUtils(K p0) {
        V vRemove;
        synchronized (this.Messages_gKt) {
            vRemove = this.IsEnabledMessageCompanion.remove(p0);
            this.IsEnabledMessage.remove(p0);
            if (vRemove != null) {
                this.WakelockPlusApi = ColorUtilsCompanion() - 1;
            }
            Unit unit = Unit.INSTANCE;
        }
        return vRemove;
    }

    public final V IsEnabledMessage(K p0) {
        synchronized (this.Messages_gKt) {
            V v = this.IsEnabledMessageCompanion.get(p0);
            if (v == null) {
                this.ToggleMessage++;
                return null;
            }
            this.IsEnabledMessage.remove(p0);
            this.IsEnabledMessage.add(p0);
            this.ColorUtils++;
            return v;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cd, code lost:
    
        throw new java.lang.IllegalStateException("map/keySet size inconsistency");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V ColorUtils(K r6, V r7) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.caches.LruCache.ColorUtils(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public String toString() {
        String string;
        synchronized (this.Messages_gKt) {
            int i = this.ColorUtils;
            int i2 = this.ToggleMessage + i;
            int i3 = i2 != 0 ? (i * 100) / i2 : 0;
            StringBuilder sb = new StringBuilder("LruCache[maxSize=");
            sb.append(this.FlutterError);
            sb.append(",hits=");
            sb.append(this.ColorUtils);
            sb.append(",misses=");
            sb.append(this.ToggleMessage);
            sb.append(",hitRate=");
            sb.append(i3);
            sb.append("%]");
            string = sb.toString();
        }
        return string;
    }

    private int ColorUtilsCompanion() {
        int i;
        synchronized (this.Messages_gKt) {
            i = this.WakelockPlusApi;
        }
        return i;
    }
}
