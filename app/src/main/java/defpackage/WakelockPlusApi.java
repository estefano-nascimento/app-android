package defpackage;

import defpackage.WakelockPlusApi;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"LWakelockPlusApi;", "", "LIsEnabledMessage;", "ColorUtilsCompanion", "()LIsEnabledMessage;", "LToggleMessage;", "p0", "", "FlutterError", "(LToggleMessage;)V", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface WakelockPlusApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.FlutterError;

    IsEnabledMessage ColorUtilsCompanion();

    void FlutterError(ToggleMessage p0);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8GX\u0086\u0084\u0002¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"LWakelockPlusApi$Companion;", "", "<init>", "()V", "Lio/flutter/plugin/common/BinaryMessenger;", "p0", "LWakelockPlusApi;", "p1", "", "FlutterError", "(Lio/flutter/plugin/common/BinaryMessenger;LWakelockPlusApi;)V", "Lio/flutter/plugin/common/MessageCodec;", "IsEnabledMessage", "Lkotlin/Lazy;", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion FlutterError = new Companion();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private static final Lazy<WakelockPlusApiCodec> ColorUtils = LazyKt.lazy(new Function0<WakelockPlusApiCodec>() { // from class: WakelockPlusApi$Companion$codec$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final WakelockPlusApiCodec invoke() {
                return WakelockPlusApiCodec.INSTANCE;
            }
        });

        private Companion() {
        }

        public final void FlutterError(BinaryMessenger p0, final WakelockPlusApi p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Lazy<WakelockPlusApiCodec> lazy = ColorUtils;
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(p0, "dev.flutter.pigeon.WakelockPlusApi.toggle", lazy.getValue());
            if (p1 != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: WakelockPlusApi$Companion$$ExternalSyntheticLambda0
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        WakelockPlusApi.Companion.ColorUtilsCompanion(p1, obj, reply);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(p0, "dev.flutter.pigeon.WakelockPlusApi.isEnabled", lazy.getValue());
            if (p1 != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: WakelockPlusApi$Companion$$ExternalSyntheticLambda1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        WakelockPlusApi.Companion.FlutterError(p1, reply);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
        }

        public static /* synthetic */ void FlutterError(WakelockPlusApi wakelockPlusApi, BasicMessageChannel.Reply reply) {
            List listFlutterError;
            Intrinsics.checkNotNullParameter(reply, "");
            try {
                listFlutterError = CollectionsKt.listOf(wakelockPlusApi.ColorUtilsCompanion());
            } catch (Throwable th) {
                listFlutterError = Messages_gKt.FlutterError(th);
            }
            reply.reply(listFlutterError);
        }

        public static /* synthetic */ void ColorUtilsCompanion(WakelockPlusApi wakelockPlusApi, Object obj, BasicMessageChannel.Reply reply) {
            List listFlutterError;
            Intrinsics.checkNotNullParameter(reply, "");
            Intrinsics.checkNotNull(obj, "");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.checkNotNull(obj2, "");
            try {
                wakelockPlusApi.FlutterError((ToggleMessage) obj2);
                listFlutterError = CollectionsKt.listOf((Object) null);
            } catch (Throwable th) {
                listFlutterError = Messages_gKt.FlutterError(th);
            }
            reply.reply(listFlutterError);
        }
    }
}
