package io.ktor.http.cio.websocket;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.cio.internals.DeflaterUtilsKt;
import io.ktor.http.cio.websocket.Frame;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@ExperimentalWebSocketExtensionApi
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002'(B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00188\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&"}, d2 = {"Lio/ktor/http/cio/websocket/WebSocketDeflateExtension;", "Lio/ktor/http/cio/websocket/WebSocketExtension;", "Lio/ktor/http/cio/websocket/WebSocketDeflateExtension$Config;", ConfigurationDownloader.CONFIG_CACHE_NAME, "<init>", "(Lio/ktor/http/cio/websocket/WebSocketDeflateExtension$Config;)V", "", "Lio/ktor/http/cio/websocket/WebSocketExtensionHeader;", "negotiatedProtocols", "", "clientNegotiation", "(Ljava/util/List;)Z", "Lio/ktor/http/cio/websocket/Frame;", "frame", "processIncomingFrame", "(Lio/ktor/http/cio/websocket/Frame;)Lio/ktor/http/cio/websocket/Frame;", "processOutgoingFrame", "requestedProtocols", "serverNegotiation", "(Ljava/util/List;)Ljava/util/List;", "Lio/ktor/http/cio/websocket/WebSocketDeflateExtension$Config;", "Ljava/util/zip/Deflater;", "deflater", "Ljava/util/zip/Deflater;", "Lio/ktor/http/cio/websocket/WebSocketExtensionFactory;", "factory", "Lio/ktor/http/cio/websocket/WebSocketExtensionFactory;", "getFactory", "()Lio/ktor/http/cio/websocket/WebSocketExtensionFactory;", "incomingContextTakeover", "Z", "Ljava/util/zip/Inflater;", "inflater", "Ljava/util/zip/Inflater;", "outgoingContextTakeover", "protocols", "Ljava/util/List;", "getProtocols", "()Ljava/util/List;", "Companion", "Config"}, k = 1, mv = {1, 4, 1})
public final class WebSocketDeflateExtension implements WebSocketExtension<Config> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AttributeKey<WebSocketDeflateExtension> key = new AttributeKey<>("WebsocketDeflateExtension");
    private static final boolean rsv1 = true;
    private static final boolean rsv2 = false;
    private static final boolean rsv3 = false;
    private final Config config;
    private final Deflater deflater;
    private final WebSocketExtensionFactory<Config, ? extends WebSocketExtension<Config>> factory;
    private boolean incomingContextTakeover;
    private final Inflater inflater;
    private boolean outgoingContextTakeover;
    private final List<WebSocketExtensionHeader> protocols;

    public WebSocketDeflateExtension(Config config) {
        Intrinsics.checkNotNullParameter(config, "");
        this.config = config;
        this.factory = INSTANCE;
        this.protocols = config.build$ktor_http_cio();
        this.inflater = new Inflater(true);
        this.deflater = new Deflater(config.getCompressionLevel(), true);
        this.outgoingContextTakeover = true;
        this.incomingContextTakeover = true;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketExtension
    public final boolean clientNegotiation(List<WebSocketExtensionHeader> negotiatedProtocols) {
        Object next;
        Intrinsics.checkNotNullParameter(negotiatedProtocols, "");
        Iterator<T> it = negotiatedProtocols.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((WebSocketExtensionHeader) next).getName(), "permessage-deflate")) {
                break;
            }
        }
        WebSocketExtensionHeader webSocketExtensionHeader = (WebSocketExtensionHeader) next;
        if (webSocketExtensionHeader == null) {
            return false;
        }
        this.incomingContextTakeover = this.config.getServerNoContextTakeOver();
        this.outgoingContextTakeover = this.config.getClientNoContextTakeOver();
        for (Pair<String, String> pair : webSocketExtensionHeader.parseParameters()) {
            String strComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            switch (strComponent1.hashCode()) {
                case -708713803:
                    if (strComponent1.equals("client_no_context_takeover") && !StringsKt.isBlank(strComponent2)) {
                        StringBuilder sb = new StringBuilder("WebSocket permessage-deflate extension parameter client_no_context_takeover shouldn't have a value. Current: ");
                        sb.append(strComponent2);
                        throw new IllegalStateException(sb.toString().toString());
                    }
                    break;
                    break;
                case 646404390:
                    if (strComponent1.equals("client_max_window_bits") && !StringsKt.isBlank(strComponent2) && Integer.parseInt(strComponent2) != 15) {
                        throw new IllegalStateException("Only 15 window size is supported.".toString());
                    }
                    break;
                    break;
                case 1266201133:
                    if (strComponent1.equals("server_no_context_takeover") && !StringsKt.isBlank(strComponent2)) {
                        StringBuilder sb2 = new StringBuilder("WebSocket permessage-deflate extension parameter server_no_context_takeover shouldn't have a value. Current: ");
                        sb2.append(strComponent2);
                        throw new IllegalStateException(sb2.toString().toString());
                    }
                    break;
                    break;
                case 2034279582:
                    strComponent1.equals("server_max_window_bits");
                    break;
            }
        }
        return true;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketExtension
    public final List<WebSocketExtensionHeader> serverNegotiation(List<WebSocketExtensionHeader> requestedProtocols) {
        Object next;
        Intrinsics.checkNotNullParameter(requestedProtocols, "");
        Iterator<T> it = requestedProtocols.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((WebSocketExtensionHeader) next).getName(), "permessage-deflate")) {
                break;
            }
        }
        WebSocketExtensionHeader webSocketExtensionHeader = (WebSocketExtensionHeader) next;
        if (webSocketExtensionHeader == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair<String, String> pair : webSocketExtensionHeader.parseParameters()) {
            String strComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            if (strComponent1 != null) {
                String lowerCase = strComponent1.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                switch (lowerCase.hashCode()) {
                    case -708713803:
                        if (lowerCase.equals("client_no_context_takeover")) {
                            if (!StringsKt.isBlank(strComponent2)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            this.incomingContextTakeover = false;
                            arrayList.add("client_no_context_takeover");
                        } else {
                            StringBuilder sb = new StringBuilder("Unsupported extension parameter: (");
                            sb.append(strComponent1);
                            sb.append(", ");
                            sb.append(strComponent2);
                            sb.append(')');
                            throw new IllegalStateException(sb.toString().toString());
                        }
                        break;
                    case 646404390:
                        if (!lowerCase.equals("client_max_window_bits")) {
                            StringBuilder sb2 = new StringBuilder("Unsupported extension parameter: (");
                            sb2.append(strComponent1);
                            sb2.append(", ");
                            sb2.append(strComponent2);
                            sb2.append(')');
                            throw new IllegalStateException(sb2.toString().toString());
                        }
                        break;
                        break;
                    case 1266201133:
                        if (lowerCase.equals("server_no_context_takeover")) {
                            if (!StringsKt.isBlank(strComponent2)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            this.outgoingContextTakeover = false;
                            arrayList.add("server_no_context_takeover");
                        } else {
                            StringBuilder sb22 = new StringBuilder("Unsupported extension parameter: (");
                            sb22.append(strComponent1);
                            sb22.append(", ");
                            sb22.append(strComponent2);
                            sb22.append(')');
                            throw new IllegalStateException(sb22.toString().toString());
                        }
                        break;
                    case 2034279582:
                        if (lowerCase.equals("server_max_window_bits")) {
                            if (Integer.parseInt(strComponent2) != 15) {
                                throw new IllegalStateException("Only 15 window size is supported".toString());
                            }
                        } else {
                            StringBuilder sb222 = new StringBuilder("Unsupported extension parameter: (");
                            sb222.append(strComponent1);
                            sb222.append(", ");
                            sb222.append(strComponent2);
                            sb222.append(')');
                            throw new IllegalStateException(sb222.toString().toString());
                        }
                        break;
                    default:
                        StringBuilder sb2222 = new StringBuilder("Unsupported extension parameter: (");
                        sb2222.append(strComponent1);
                        sb2222.append(", ");
                        sb2222.append(strComponent2);
                        sb2222.append(')');
                        throw new IllegalStateException(sb2222.toString().toString());
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return CollectionsKt.listOf(new WebSocketExtensionHeader("permessage-deflate", arrayList));
    }

    @Override // io.ktor.http.cio.websocket.WebSocketExtension
    public final Frame processOutgoingFrame(Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "");
        if ((!(frame instanceof Frame.Text) && !(frame instanceof Frame.Binary)) || !this.config.getCompressCondition$ktor_http_cio().invoke(frame).booleanValue()) {
            return frame;
        }
        byte[] bArrDeflateFully = DeflaterUtilsKt.deflateFully(this.deflater, frame.getData());
        if (!this.outgoingContextTakeover) {
            this.deflater.reset();
        }
        return Frame.INSTANCE.byType(frame.getFin(), frame.getFrameType(), bArrDeflateFully, INSTANCE.getRsv1(), frame.getRsv2(), frame.getRsv3());
    }

    @Override // io.ktor.http.cio.websocket.WebSocketExtension
    public final Frame processIncomingFrame(Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "");
        if (!frame.getRsv1()) {
            return frame;
        }
        if (!(frame instanceof Frame.Text) && !(frame instanceof Frame.Binary)) {
            return frame;
        }
        byte[] bArrInflateFully = DeflaterUtilsKt.inflateFully(this.inflater, frame.getData());
        if (!this.incomingContextTakeover) {
            this.inflater.reset();
        }
        return Frame.INSTANCE.byType(frame.getFin(), frame.getFrameType(), bArrInflateFully, !INSTANCE.getRsv1(), frame.getRsv2(), frame.getRsv3());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000e\u001a\u00020\r2\u0017\u0010\f\u001a\u0013\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0015\u001a\u00020\r2\u001d\u0010\f\u001a\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u0015\u0010\u000fR\"\u0010\u0016\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000fR\"\u0010!\u001a\u00020\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0013R4\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0014\u0012\u0004\u0012\u00020\r0\b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010\u000fR\"\u0010)\u001a\u00020\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0017\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001b"}, d2 = {"Lio/ktor/http/cio/websocket/WebSocketDeflateExtension$Config;", "", "<init>", "()V", "", "Lio/ktor/http/cio/websocket/WebSocketExtensionHeader;", "build$ktor_http_cio", "()Ljava/util/List;", "Lkotlin/Function1;", "Lio/ktor/http/cio/websocket/Frame;", "Lkotlin/ParameterName;", "", "block", "", "compressIf", "(Lkotlin/jvm/functions/Function1;)V", "", "bytes", "compressIfBiggerThan", "(I)V", "", "configureProtocols", "clientNoContextTakeOver", "Z", "getClientNoContextTakeOver", "()Z", "setClientNoContextTakeOver", "(Z)V", "compressCondition", "Lkotlin/jvm/functions/Function1;", "getCompressCondition$ktor_http_cio", "()Lkotlin/jvm/functions/Function1;", "setCompressCondition$ktor_http_cio", "compressionLevel", "I", "getCompressionLevel", "()I", "setCompressionLevel", "manualConfig", "getManualConfig$ktor_http_cio", "setManualConfig$ktor_http_cio", "serverNoContextTakeOver", "getServerNoContextTakeOver", "setServerNoContextTakeOver"}, k = 1, mv = {1, 4, 1})
    public static final class Config {
        private boolean clientNoContextTakeOver;
        private boolean serverNoContextTakeOver;
        private int compressionLevel = -1;
        private Function1<? super List<WebSocketExtensionHeader>, Unit> manualConfig = new Function1<List<WebSocketExtensionHeader>, Unit>() { // from class: io.ktor.http.cio.websocket.WebSocketDeflateExtension$Config$manualConfig$1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(List<WebSocketExtensionHeader> list) {
                invoke2(list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<WebSocketExtensionHeader> list) {
                Intrinsics.checkNotNullParameter(list, "");
            }
        };
        private Function1<? super Frame, Boolean> compressCondition = new Function1<Frame, Boolean>() { // from class: io.ktor.http.cio.websocket.WebSocketDeflateExtension$Config$compressCondition$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Frame frame) {
                return Boolean.valueOf(invoke2(frame));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(Frame frame) {
                Intrinsics.checkNotNullParameter(frame, "");
                return true;
            }
        };

        public final void configureProtocols(final Function1<? super List<WebSocketExtensionHeader>, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "");
            this.manualConfig = new Function1<List<WebSocketExtensionHeader>, Unit>() { // from class: io.ktor.http.cio.websocket.WebSocketDeflateExtension$Config$configureProtocols$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(List<WebSocketExtensionHeader> list) {
                    invoke2(list);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<WebSocketExtensionHeader> list) {
                    Intrinsics.checkNotNullParameter(list, "");
                    this.this$0.getManualConfig$ktor_http_cio().invoke(list);
                    block.invoke(list);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
        }

        public final void compressIf(final Function1<? super Frame, Boolean> block) {
            Intrinsics.checkNotNullParameter(block, "");
            final Function1<? super Frame, Boolean> function1 = this.compressCondition;
            this.compressCondition = new Function1<Frame, Boolean>() { // from class: io.ktor.http.cio.websocket.WebSocketDeflateExtension$Config$compressIf$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Boolean invoke(Frame frame) {
                    return Boolean.valueOf(invoke2(frame));
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(Frame frame) {
                    Intrinsics.checkNotNullParameter(frame, "");
                    return ((Boolean) block.invoke(frame)).booleanValue() && ((Boolean) function1.invoke(frame)).booleanValue();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
        }

        public final void compressIfBiggerThan(final int bytes) {
            compressIf(new Function1<Frame, Boolean>() { // from class: io.ktor.http.cio.websocket.WebSocketDeflateExtension$Config$compressIfBiggerThan$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Boolean invoke(Frame frame) {
                    return Boolean.valueOf(invoke2(frame));
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final boolean invoke2(Frame frame) {
                    Intrinsics.checkNotNullParameter(frame, "");
                    return frame.getData().length > bytes;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }

        public final List<WebSocketExtensionHeader> build$ktor_http_cio() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (this.clientNoContextTakeOver) {
                arrayList2.add("client_no_context_takeover");
            }
            if (this.serverNoContextTakeOver) {
                arrayList2.add("server_no_context_takeover");
            }
            arrayList.add(new WebSocketExtensionHeader("permessage-deflate", arrayList2));
            this.manualConfig.invoke(arrayList);
            return arrayList;
        }

        public final void setServerNoContextTakeOver(boolean z) {
            this.serverNoContextTakeOver = z;
        }

        public final void setManualConfig$ktor_http_cio(Function1<? super List<WebSocketExtensionHeader>, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "");
            this.manualConfig = function1;
        }

        public final void setCompressionLevel(int i) {
            this.compressionLevel = i;
        }

        public final void setCompressCondition$ktor_http_cio(Function1<? super Frame, Boolean> function1) {
            Intrinsics.checkNotNullParameter(function1, "");
            this.compressCondition = function1;
        }

        public final void setClientNoContextTakeOver(boolean z) {
            this.clientNoContextTakeOver = z;
        }

        public final boolean getServerNoContextTakeOver() {
            return this.serverNoContextTakeOver;
        }

        public final Function1<List<WebSocketExtensionHeader>, Unit> getManualConfig$ktor_http_cio() {
            return this.manualConfig;
        }

        public final int getCompressionLevel() {
            return this.compressionLevel;
        }

        public final Function1<Frame, Boolean> getCompressCondition$ktor_http_cio() {
            return this.compressCondition;
        }

        public final boolean getClientNoContextTakeOver() {
            return this.clientNoContextTakeOver;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0017X\u0097D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00118\u0017X\u0097D¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00118\u0017X\u0097D¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015"}, d2 = {"Lio/ktor/http/cio/websocket/WebSocketDeflateExtension$Companion;", "Lio/ktor/http/cio/websocket/WebSocketExtensionFactory;", "Lio/ktor/http/cio/websocket/WebSocketDeflateExtension$Config;", "Lio/ktor/http/cio/websocket/WebSocketDeflateExtension;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", ConfigurationDownloader.CONFIG_CACHE_NAME, "install", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/http/cio/websocket/WebSocketDeflateExtension;", "Lio/ktor/util/AttributeKey;", Constants.KEY, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "", "rsv1", "Z", "getRsv1", "()Z", "rsv2", "getRsv2", "rsv3", "getRsv3"}, k = 1, mv = {1, 4, 1})
    public static final class Companion implements WebSocketExtensionFactory<Config, WebSocketDeflateExtension> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.http.cio.websocket.WebSocketExtensionFactory
        public final AttributeKey<WebSocketDeflateExtension> getKey() {
            return WebSocketDeflateExtension.key;
        }

        @Override // io.ktor.http.cio.websocket.WebSocketExtensionFactory
        public final boolean getRsv1() {
            return WebSocketDeflateExtension.rsv1;
        }

        @Override // io.ktor.http.cio.websocket.WebSocketExtensionFactory
        public final boolean getRsv2() {
            return WebSocketDeflateExtension.rsv2;
        }

        @Override // io.ktor.http.cio.websocket.WebSocketExtensionFactory
        public final boolean getRsv3() {
            return WebSocketDeflateExtension.rsv3;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.http.cio.websocket.WebSocketExtensionFactory
        public final WebSocketDeflateExtension install(Function1<? super Config, Unit> config) {
            Intrinsics.checkNotNullParameter(config, "");
            Config config2 = new Config();
            config.invoke(config2);
            return new WebSocketDeflateExtension(config2);
        }
    }

    @Override // io.ktor.http.cio.websocket.WebSocketExtension
    public final List<WebSocketExtensionHeader> getProtocols() {
        return this.protocols;
    }

    @Override // io.ktor.http.cio.websocket.WebSocketExtension
    public final WebSocketExtensionFactory<Config, ? extends WebSocketExtension<Config>> getFactory() {
        return this.factory;
    }
}
