package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;
import rico.com.br.library.bull.socketsdk.connection.socket.error.BullConnectionRequiredException;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketSendRequestException;
import rico.com.br.library.bull.socketsdk.data.model.SocketRequest;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class BaseSocket$sendMessage$sendMessage$1<T> implements MaybeOnSubscribe {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ boolean ColorUtilsCompanion;
    final /* synthetic */ BaseSocket IsEnabledMessage;
    final /* synthetic */ SocketRequest<T> IsEnabledMessageCompanion;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<Unit> maybeEmitter) {
        Intrinsics.checkNotNullParameter(maybeEmitter, "");
        MessageType responseType = this.IsEnabledMessageCompanion.getResponseType();
        int i = responseType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[responseType.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (this.IsEnabledMessage.ToggleMessage.get() != BaseSocket.SocketState.ColorUtils && !maybeEmitter.isDisposed()) {
                    maybeEmitter.onError(new BullConnectionRequiredException());
                }
            } else if (this.IsEnabledMessage.ToggleMessage.get() != BaseSocket.SocketState.IsEnabledMessageCompanion && this.IsEnabledMessage.ToggleMessage.get() != BaseSocket.SocketState.ColorUtils && !maybeEmitter.isDisposed()) {
                maybeEmitter.onError(new BullConnectionRequiredException());
            }
        } else if (this.IsEnabledMessage.ToggleMessage.get() != BaseSocket.SocketState.IsEnabledMessageCompanion && !maybeEmitter.isDisposed()) {
            maybeEmitter.onError(new BullConnectionRequiredException());
        }
        try {
            this.IsEnabledMessage.ColorUtilsCompanion(this.IsEnabledMessageCompanion.getRequestMapper().parseToRequest(this.ColorUtils));
        } catch (Exception e) {
            if (this.ColorUtilsCompanion && !maybeEmitter.isDisposed()) {
                maybeEmitter.onError(new SocketSendRequestException(e));
            }
            z = false;
        }
        if (maybeEmitter.isDisposed()) {
            return;
        }
        if (z) {
            maybeEmitter.onSuccess(Unit.INSTANCE);
        } else {
            maybeEmitter.onComplete();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            try {
                iArr[MessageType.ICustomTabsServiceStub.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MessageType.MediaBrowserCompatSearchResultReceiver.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BaseSocket$sendMessage$sendMessage$1(SocketRequest<T> socketRequest, BaseSocket baseSocket, int i, boolean z) {
        this.IsEnabledMessageCompanion = socketRequest;
        this.IsEnabledMessage = baseSocket;
        this.ColorUtils = i;
        this.ColorUtilsCompanion = z;
    }
}
