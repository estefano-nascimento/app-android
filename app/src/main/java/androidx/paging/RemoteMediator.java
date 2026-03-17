package androidx.paging;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalPagingApi
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH¦@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/RemoteMediator;", "", "Key", "Value", "<init>", "()V", "Landroidx/paging/RemoteMediator$InitializeAction;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/PagingState;", "p1", "Landroidx/paging/RemoteMediator$MediatorResult;", "IsEnabledMessage", "InitializeAction", "MediatorResult"}, k = 1, mv = {1, 4, 2})
public abstract class RemoteMediator<Key, Value> {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Landroidx/paging/RemoteMediator$InitializeAction;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
    public enum InitializeAction {
        LAUNCH_INITIAL_REFRESH,
        SKIP_INITIAL_REFRESH
    }

    public abstract Object IsEnabledMessage();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Landroidx/paging/RemoteMediator$MediatorResult;", "", "<init>", "()V", "Error", "Success", "Landroidx/paging/RemoteMediator$MediatorResult$Error;", "Landroidx/paging/RemoteMediator$MediatorResult$Success;"}, k = 1, mv = {1, 4, 2})
    public static abstract class MediatorResult {
        private MediatorResult() {
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005"}, d2 = {"Landroidx/paging/RemoteMediator$MediatorResult$Error;", "Landroidx/paging/RemoteMediator$MediatorResult;", "", "IsEnabledMessage", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "FlutterError"}, k = 1, mv = {1, 4, 2})
        public static final class Error extends MediatorResult {

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final Throwable FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
            public final Throwable getFlutterError() {
                return this.FlutterError;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u0017\u0010\u0005\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/paging/RemoteMediator$MediatorResult$Success;", "Landroidx/paging/RemoteMediator$MediatorResult;", "", "ColorUtilsCompanion", "Z", "ColorUtils", "()Z"}, k = 1, mv = {1, 4, 2})
        public static final class Success extends MediatorResult {

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final boolean ColorUtils;

            /* JADX INFO: renamed from: ColorUtils, reason: from getter */
            public final boolean getColorUtils() {
                return this.ColorUtils;
            }
        }
    }

    public static Object IsEnabledMessageCompanion() {
        return InitializeAction.LAUNCH_INITIAL_REFRESH;
    }
}
