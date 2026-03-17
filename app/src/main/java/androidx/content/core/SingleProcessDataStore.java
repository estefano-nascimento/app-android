package androidx.content.core;

import androidx.content.core.SingleProcessDataStore;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 ;*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003;<=Bw\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00125\b\u0002\u0010\u000f\u001a/\u0012+\u0012)\b\u0001\u0012\u000f\u0012\r\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t0\b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0017\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u0013\u0010\u001c\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u0013\u0010\u001d\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0019JD\u0010\u001d\u001a\u00028\u00002'\u0010\u0005\u001a#\b\u0001\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t2\u0006\u0010\u0007\u001a\u00020\u001eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001fJ<\u0010\u001b\u001a\u00028\u00002'\u0010\u0005\u001a#\b\u0001\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010 J\u001b\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010!R\u0014\u0010\u0017\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010#R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000(8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001c\u0010+R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000-0,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u0010)\u001a\u00020\u00048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b\u0017\u00102RH\u00100\u001a1\u0012+\u0012)\b\u0001\u0012\u000f\u0012\r\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t\u0018\u00010\b8\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00103\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010:\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore;", "T", "Landroidx/datastore/core/DataStore;", "Lkotlin/Function0;", "Ljava/io/File;", "p0", "Landroidx/datastore/core/Serializer;", "p1", "", "Lkotlin/Function2;", "Landroidx/datastore/core/InitializerApi;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "", "p2", "Landroidx/datastore/core/CorruptionHandler;", "p3", "Lkotlinx/coroutines/CoroutineScope;", "p4", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/datastore/core/Serializer;Ljava/util/List;Landroidx/datastore/core/CorruptionHandler;Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", "ColorUtils", "(Landroidx/datastore/core/SingleProcessDataStore$Message$Update;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ljava/lang/String;", "Landroidx/datastore/core/SimpleActor;", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "Landroidx/datastore/core/SimpleActor;", "Landroidx/datastore/core/CorruptionHandler;", "Lkotlinx/coroutines/flow/Flow;", "WakelockPlusApi", "Lkotlinx/coroutines/flow/Flow;", "()Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/datastore/core/State;", "ToggleMessageCompanion", "Lkotlinx/coroutines/flow/MutableStateFlow;", "ToggleMessage", "Lkotlin/Lazy;", "()Ljava/io/File;", "Messages_gKt", "Ljava/util/List;", "WakelockPlusApiCompanion", "Lkotlin/jvm/functions/Function0;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lkotlinx/coroutines/CoroutineScope;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/datastore/core/Serializer;", "Companion", "Message", "UncloseableOutputStream"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SingleProcessDataStore<T> implements DataStore<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SimpleActor<Message<T>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CorruptionHandler<T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private List<? extends Function2<? super InitializerApi<T>, ? super Continuation<? super Unit>, ? extends Object>> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableStateFlow<State<T>> IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Flow<T> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Function0<File> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Serializer<T> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final CoroutineScope Messages_gKt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> ColorUtils = new LinkedHashSet();
    private static final Object ColorUtilsCompanion = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    public SingleProcessDataStore(Function0<? extends File> function0, Serializer<T> serializer, List<? extends Function2<? super InitializerApi<T>, ? super Continuation<? super Unit>, ? extends Object>> list, CorruptionHandler<T> corruptionHandler, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(serializer, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(corruptionHandler, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        this.ToggleMessageCompanion = function0;
        this.WakelockPlusApiCompanion = serializer;
        this.IsEnabledMessageCompanion = corruptionHandler;
        this.Messages_gKt = coroutineScope;
        this.FlutterError = FlowKt.FlutterError(new SingleProcessDataStore$data$1(this, null));
        this.ColorUtils = ".tmp";
        this.WakelockPlusApi = LazyKt.lazy(new Function0<File>(this) { // from class: androidx.datastore.core.SingleProcessDataStore$file$2
            final /* synthetic */ SingleProcessDataStore<T> FlutterError;

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final File invoke() {
                File file = (File) ((SingleProcessDataStore) this.FlutterError).ToggleMessageCompanion.invoke();
                String absolutePath = file.getAbsolutePath();
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.INSTANCE;
                synchronized (SingleProcessDataStore.Companion.IsEnabledMessageCompanion()) {
                    SingleProcessDataStore.Companion companion2 = SingleProcessDataStore.INSTANCE;
                    if (!(!SingleProcessDataStore.Companion.IsEnabledMessage().contains(absolutePath))) {
                        StringBuilder sb = new StringBuilder("There are multiple DataStores active for the same file: ");
                        sb.append(file);
                        sb.append(". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).");
                        throw new IllegalStateException(sb.toString().toString());
                    }
                    SingleProcessDataStore.Companion companion3 = SingleProcessDataStore.INSTANCE;
                    Set<String> setIsEnabledMessage = SingleProcessDataStore.Companion.IsEnabledMessage();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "");
                    setIsEnabledMessage.add(absolutePath);
                }
                return file;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.FlutterError = this;
            }
        });
        this.IsEnabledMessage = StateFlowKt.IsEnabledMessage(UnInitialized.INSTANCE);
        this.ToggleMessage = CollectionsKt.toList(list);
        this.ColorUtilsCompanion = new SimpleActor<>(coroutineScope, new Function1<Throwable, Unit>(this) { // from class: androidx.datastore.core.SingleProcessDataStore$actor$1
            final /* synthetic */ SingleProcessDataStore<T> ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Throwable th) {
                IsEnabledMessageCompanion(th);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Throwable th) {
                if (th != null) {
                    ((SingleProcessDataStore) this.ColorUtilsCompanion).IsEnabledMessage.ColorUtilsCompanion(new Final(th));
                }
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.INSTANCE;
                Object objIsEnabledMessageCompanion = SingleProcessDataStore.Companion.IsEnabledMessageCompanion();
                SingleProcessDataStore<T> singleProcessDataStore = this.ColorUtilsCompanion;
                synchronized (objIsEnabledMessageCompanion) {
                    SingleProcessDataStore.Companion companion2 = SingleProcessDataStore.INSTANCE;
                    SingleProcessDataStore.Companion.IsEnabledMessage().remove(singleProcessDataStore.ColorUtils().getAbsolutePath());
                    Unit unit = Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.ColorUtilsCompanion = this;
            }
        }, new Function2<Message<T>, Throwable, Unit>() { // from class: androidx.datastore.core.SingleProcessDataStore$actor$2
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Object obj, Throwable th) {
                ColorUtils((SingleProcessDataStore.Message) obj, th);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(SingleProcessDataStore.Message<T> message, Throwable th) {
                Intrinsics.checkNotNullParameter(message, "");
                if (message instanceof SingleProcessDataStore.Message.Update) {
                    CompletableDeferred<T> completableDeferredColorUtilsCompanion = ((SingleProcessDataStore.Message.Update) message).ColorUtilsCompanion();
                    if (th == null) {
                        th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                    }
                    completableDeferredColorUtilsCompanion.FlutterError(th);
                }
            }
        }, new SingleProcessDataStore$actor$3(this, null));
    }

    public static final /* synthetic */ Object ColorUtils(SingleProcessDataStore singleProcessDataStore, Message.Read read, Continuation continuation) {
        State<T> stateColorUtilsCompanion = singleProcessDataStore.IsEnabledMessage.ColorUtilsCompanion();
        if (!(stateColorUtilsCompanion instanceof Data)) {
            if (stateColorUtilsCompanion instanceof ReadException) {
                if (stateColorUtilsCompanion == read.ColorUtilsCompanion()) {
                    Object objIsEnabledMessage = singleProcessDataStore.IsEnabledMessage((Continuation<? super Unit>) continuation);
                    return objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage : Unit.INSTANCE;
                }
            } else {
                if (Intrinsics.areEqual(stateColorUtilsCompanion, UnInitialized.INSTANCE)) {
                    Object objIsEnabledMessage2 = singleProcessDataStore.IsEnabledMessage((Continuation<? super Unit>) continuation);
                    return objIsEnabledMessage2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage2 : Unit.INSTANCE;
                }
                if (stateColorUtilsCompanion instanceof Final) {
                    throw new IllegalStateException("Can't read in final state.".toString());
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.content.core.DataStore
    public final Object IsEnabledMessage(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        CompletableDeferred completableDeferredIsEnabledMessageCompanion = CompletableDeferredKt.IsEnabledMessageCompanion();
        this.ColorUtilsCompanion.FlutterError(new Message.Update(function2, completableDeferredIsEnabledMessageCompanion, this.IsEnabledMessage.ColorUtilsCompanion(), continuation.getContext()));
        return completableDeferredIsEnabledMessageCompanion.IsEnabledMessageCompanion(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File ColorUtils() {
        return (File) this.WakelockPlusApi.getValue();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message;", "T", "", "<init>", "()V", "Read", "Update", "Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", "Landroidx/datastore/core/SingleProcessDataStore$Message$Update;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static abstract class Message<T> {
        private Message() {
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", "T", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "Landroidx/datastore/core/State;", "p0", "<init>", "(Landroidx/datastore/core/State;)V", "ColorUtilsCompanion", "Landroidx/datastore/core/State;", "()Landroidx/datastore/core/State;", "ColorUtils"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Read<T> extends Message<T> {

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final State<T> ColorUtils;

            public Read(State<T> state) {
                super(null);
                this.ColorUtils = state;
            }

            public final State<T> ColorUtilsCompanion() {
                return this.ColorUtils;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002BY\u0012'\u0010\u0007\u001a#\b\u0001\u0012\t\u0012\u00078\u0002¢\u0006\u0002\b\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\b8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R>\u0010\u0013\u001a#\b\u0001\u0012\t\u0012\u00078\u0002¢\u0006\u0002\b\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00038\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", "T", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "p0", "Lkotlinx/coroutines/CompletableDeferred;", "p1", "Landroidx/datastore/core/State;", "p2", "Lkotlin/coroutines/CoroutineContext;", "p3", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/CompletableDeferred;Landroidx/datastore/core/State;Lkotlin/coroutines/CoroutineContext;)V", "ColorUtilsCompanion", "Lkotlinx/coroutines/CompletableDeferred;", "()Lkotlinx/coroutines/CompletableDeferred;", "IsEnabledMessage", "Lkotlin/coroutines/CoroutineContext;", "IsEnabledMessageCompanion", "()Lkotlin/coroutines/CoroutineContext;", "FlutterError", "Landroidx/datastore/core/State;", "()Landroidx/datastore/core/State;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Update<T> extends Message<T> {
            private final CompletableDeferred<T> ColorUtilsCompanion;
            private final State<T> FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final CoroutineContext IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final Function2<T, Continuation<? super T>, Object> IsEnabledMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Update(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, CompletableDeferred<T> completableDeferred, State<T> state, CoroutineContext coroutineContext) {
                super(null);
                Intrinsics.checkNotNullParameter(function2, "");
                Intrinsics.checkNotNullParameter(completableDeferred, "");
                Intrinsics.checkNotNullParameter(coroutineContext, "");
                this.IsEnabledMessage = function2;
                this.ColorUtilsCompanion = completableDeferred;
                this.FlutterError = state;
                this.IsEnabledMessageCompanion = coroutineContext;
            }

            public final Function2<T, Continuation<? super T>, Object> FlutterError() {
                return this.IsEnabledMessage;
            }

            public final State<T> IsEnabledMessage() {
                return this.FlutterError;
            }

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
            public final CoroutineContext getIsEnabledMessageCompanion() {
                return this.IsEnabledMessageCompanion;
            }

            public final CompletableDeferred<T> ColorUtilsCompanion() {
                return this.ColorUtilsCompanion;
            }
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.datastore.core.SingleProcessDataStore, androidx.datastore.core.SingleProcessDataStore<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update, androidx.datastore.core.SingleProcessDataStore$Message$Update<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(androidx.datastore.core.SingleProcessDataStore.Message.Update<T> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.ColorUtils(androidx.datastore.core.SingleProcessDataStore$Message$Update, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.content.core.SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 r0 = (androidx.content.core.SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.ColorUtils
            int r5 = r5 + r2
            r0.ColorUtils = r5
            goto L19
        L14:
            androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 r0 = new androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.FlutterError
            androidx.datastore.core.SingleProcessDataStore r0 = (androidx.content.core.SingleProcessDataStore) r0
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L2e
            goto L46
        L2e:
            r5 = move-exception
            goto L4b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.FlutterError = r4     // Catch: java.lang.Throwable -> L49
            r0.ColorUtils = r3     // Catch: java.lang.Throwable -> L49
            java.lang.Object r5 = r4.ColorUtils(r0)     // Catch: java.lang.Throwable -> L49
            if (r5 != r1) goto L46
            return r1
        L46:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L49:
            r5 = move-exception
            r0 = r4
        L4b:
            kotlinx.coroutines.flow.MutableStateFlow<androidx.datastore.core.State<T>> r0 = r0.IsEnabledMessage
            androidx.datastore.core.ReadException r1 = new androidx.datastore.core.ReadException
            r1.<init>(r5)
            r0.ColorUtilsCompanion(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.content.core.SingleProcessDataStore$readAndInitOrPropagateFailure$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateFailure$1 r0 = (androidx.content.core.SingleProcessDataStore$readAndInitOrPropagateFailure$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.ColorUtils
            int r5 = r5 + r2
            r0.ColorUtils = r5
            goto L19
        L14:
            androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateFailure$1 r0 = new androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateFailure$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.IsEnabledMessage
            androidx.datastore.core.SingleProcessDataStore r0 = (androidx.content.core.SingleProcessDataStore) r0
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L2e
            goto L52
        L2e:
            r5 = move-exception
            goto L48
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.IsEnabledMessage = r4     // Catch: java.lang.Throwable -> L46
            r0.ColorUtils = r3     // Catch: java.lang.Throwable -> L46
            java.lang.Object r5 = r4.ColorUtils(r0)     // Catch: java.lang.Throwable -> L46
            if (r5 != r1) goto L52
            return r1
        L46:
            r5 = move-exception
            r0 = r4
        L48:
            kotlinx.coroutines.flow.MutableStateFlow<androidx.datastore.core.State<T>> r0 = r0.IsEnabledMessage
            androidx.datastore.core.ReadException r1 = new androidx.datastore.core.ReadException
            r1.<init>(r5)
            r0.ColorUtilsCompanion(r1)
        L52:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws androidx.content.core.CorruptionException, java.io.FileNotFoundException {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.datastore.core.SingleProcessDataStore, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.datastore.core.SingleProcessDataStore, androidx.datastore.core.SingleProcessDataStore<T>, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super T> r8) throws androidx.content.core.CorruptionException, java.io.FileNotFoundException {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.content.core.SingleProcessDataStore$readDataOrHandleCorruption$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.datastore.core.SingleProcessDataStore$readDataOrHandleCorruption$1 r0 = (androidx.content.core.SingleProcessDataStore$readDataOrHandleCorruption$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.IsEnabledMessage
            int r8 = r8 + r2
            r0.IsEnabledMessage = r8
            goto L19
        L14:
            androidx.datastore.core.SingleProcessDataStore$readDataOrHandleCorruption$1 r0 = new androidx.datastore.core.SingleProcessDataStore$readDataOrHandleCorruption$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L56
            if (r2 == r5) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r1 = r0.IsEnabledMessageCompanion
            java.lang.Object r0 = r0.ColorUtils
            androidx.datastore.core.CorruptionException r0 = (androidx.content.core.CorruptionException) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.io.IOException -> L36
            goto L88
        L36:
            r8 = move-exception
            goto L8b
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L40:
            java.lang.Object r2 = r0.IsEnabledMessageCompanion
            androidx.datastore.core.CorruptionException r2 = (androidx.content.core.CorruptionException) r2
            java.lang.Object r4 = r0.ColorUtils
            androidx.datastore.core.SingleProcessDataStore r4 = (androidx.content.core.SingleProcessDataStore) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7a
        L4c:
            java.lang.Object r2 = r0.ColorUtils
            androidx.datastore.core.SingleProcessDataStore r2 = (androidx.content.core.SingleProcessDataStore) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: androidx.content.core.CorruptionException -> L54
            goto L64
        L54:
            r8 = move-exception
            goto L67
        L56:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.ColorUtils = r7     // Catch: androidx.content.core.CorruptionException -> L65
            r0.IsEnabledMessage = r5     // Catch: androidx.content.core.CorruptionException -> L65
            java.lang.Object r8 = r7.ColorUtilsCompanion(r0)     // Catch: androidx.content.core.CorruptionException -> L65
            if (r8 != r1) goto L64
            return r1
        L64:
            return r8
        L65:
            r8 = move-exception
            r2 = r7
        L67:
            androidx.datastore.core.CorruptionHandler<T> r5 = r2.IsEnabledMessageCompanion
            r0.ColorUtils = r2
            r0.IsEnabledMessageCompanion = r8
            r0.IsEnabledMessage = r4
            java.lang.Object r4 = r5.ColorUtils(r8)
            if (r4 != r1) goto L76
            return r1
        L76:
            r6 = r2
            r2 = r8
            r8 = r4
            r4 = r6
        L7a:
            r0.ColorUtils = r2     // Catch: java.io.IOException -> L89
            r0.IsEnabledMessageCompanion = r8     // Catch: java.io.IOException -> L89
            r0.IsEnabledMessage = r3     // Catch: java.io.IOException -> L89
            java.lang.Object r0 = r4.ColorUtils(r8, r0)     // Catch: java.io.IOException -> L89
            if (r0 != r1) goto L87
            return r1
        L87:
            r1 = r8
        L88:
            return r1
        L89:
            r8 = move-exception
            r0 = r2
        L8b:
            r1 = r0
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.ExceptionsKt.addSuppressed(r1, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.SingleProcessDataStore$readData$1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super T> r7) throws java.io.FileNotFoundException {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.content.core.SingleProcessDataStore$readData$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.datastore.core.SingleProcessDataStore$readData$1 r0 = (androidx.content.core.SingleProcessDataStore$readData$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.ColorUtilsCompanion
            int r7 = r7 + r2
            r0.ColorUtilsCompanion = r7
            goto L19
        L14:
            androidx.datastore.core.SingleProcessDataStore$readData$1 r0 = new androidx.datastore.core.SingleProcessDataStore$readData$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r1 = r0.IsEnabledMessage
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r2 = r0.IsEnabledMessageCompanion
            java.io.Closeable r2 = (java.io.Closeable) r2
            java.lang.Object r0 = r0.FlutterError
            androidx.datastore.core.SingleProcessDataStore r0 = (androidx.content.core.SingleProcessDataStore) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L36
            goto L68
        L36:
            r7 = move-exception
            goto L70
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L76
            java.io.File r2 = r6.ColorUtils()     // Catch: java.io.FileNotFoundException -> L76
            r7.<init>(r2)     // Catch: java.io.FileNotFoundException -> L76
            r2 = r7
            java.io.Closeable r2 = (java.io.Closeable) r2     // Catch: java.io.FileNotFoundException -> L76
            r7 = r2
            java.io.FileInputStream r7 = (java.io.FileInputStream) r7     // Catch: java.lang.Throwable -> L6e
            androidx.datastore.core.Serializer<T> r4 = r6.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L6e
            java.io.InputStream r7 = (java.io.InputStream) r7     // Catch: java.lang.Throwable -> L6e
            r0.FlutterError = r6     // Catch: java.lang.Throwable -> L6e
            r0.IsEnabledMessageCompanion = r2     // Catch: java.lang.Throwable -> L6e
            r5 = 0
            r0.IsEnabledMessage = r5     // Catch: java.lang.Throwable -> L6e
            r0.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r7 = r4.ColorUtilsCompanion(r7)     // Catch: java.lang.Throwable -> L6e
            if (r7 != r1) goto L66
            return r1
        L66:
            r0 = r6
            r1 = r5
        L68:
            kotlin.io.CloseableKt.closeFinally(r2, r1)     // Catch: java.io.FileNotFoundException -> L6c
            return r7
        L6c:
            r7 = move-exception
            goto L78
        L6e:
            r7 = move-exception
            r0 = r6
        L70:
            throw r7     // Catch: java.lang.Throwable -> L71
        L71:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r7)     // Catch: java.io.FileNotFoundException -> L6c
            throw r1     // Catch: java.io.FileNotFoundException -> L6c
        L76:
            r7 = move-exception
            r0 = r6
        L78:
            java.io.File r1 = r0.ColorUtils()
            boolean r1 = r1.exists()
            if (r1 != 0) goto L89
            androidx.datastore.core.Serializer<T> r7 = r0.WakelockPlusApiCompanion
            java.lang.Object r7 = r7.IsEnabledMessage()
            return r7
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r8, kotlin.coroutines.CoroutineContext r9, kotlin.coroutines.Continuation<? super T> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof androidx.content.core.SingleProcessDataStore$transformAndWrite$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.datastore.core.SingleProcessDataStore$transformAndWrite$1 r0 = (androidx.content.core.SingleProcessDataStore$transformAndWrite$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.FlutterError
            int r10 = r10 + r2
            r0.FlutterError = r10
            goto L19
        L14:
            androidx.datastore.core.SingleProcessDataStore$transformAndWrite$1 r0 = new androidx.datastore.core.SingleProcessDataStore$transformAndWrite$1
            r0.<init>(r7, r10)
        L19:
            java.lang.Object r10 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r8 = r0.IsEnabledMessage
            java.lang.Object r9 = r0.IsEnabledMessageCompanion
            androidx.datastore.core.SingleProcessDataStore r9 = (androidx.content.core.SingleProcessDataStore) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L91
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            java.lang.Object r8 = r0.ColorUtils
            java.lang.Object r9 = r0.IsEnabledMessage
            androidx.datastore.core.Data r9 = (androidx.content.core.Data) r9
            java.lang.Object r2 = r0.IsEnabledMessageCompanion
            androidx.datastore.core.SingleProcessDataStore r2 = (androidx.content.core.SingleProcessDataStore) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L76
        L4a:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.MutableStateFlow<androidx.datastore.core.State<T>> r10 = r7.IsEnabledMessage
            java.lang.Object r10 = r10.ColorUtilsCompanion()
            androidx.datastore.core.Data r10 = (androidx.content.core.Data) r10
            r10.IsEnabledMessageCompanion()
            java.lang.Object r2 = r10.ColorUtilsCompanion()
            androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1 r6 = new androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1
            r6.<init>(r8, r2, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r0.IsEnabledMessageCompanion = r7
            r0.IsEnabledMessage = r10
            r0.ColorUtils = r2
            r0.FlutterError = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.IsEnabledMessageCompanion(r9, r6, r0)
            if (r8 != r1) goto L72
            return r1
        L72:
            r9 = r10
            r10 = r8
            r8 = r2
            r2 = r7
        L76:
            r9.IsEnabledMessageCompanion()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r9 == 0) goto L80
            goto La3
        L80:
            r0.IsEnabledMessageCompanion = r2
            r0.IsEnabledMessage = r10
            r0.ColorUtils = r5
            r0.FlutterError = r3
            java.lang.Object r8 = r2.ColorUtils(r10, r0)
            if (r8 != r1) goto L8f
            return r1
        L8f:
            r8 = r10
            r9 = r2
        L91:
            kotlinx.coroutines.flow.MutableStateFlow<androidx.datastore.core.State<T>> r9 = r9.IsEnabledMessage
            if (r8 == 0) goto L9a
            int r10 = r8.hashCode()
            goto L9b
        L9a:
            r10 = 0
        L9b:
            androidx.datastore.core.Data r0 = new androidx.datastore.core.Data
            r0.<init>(r8, r10)
            r9.ColorUtilsCompanion(r0)
        La3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.FlutterError(kotlin.jvm.functions.Function2, kotlin.coroutines.CoroutineContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(T r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SingleProcessDataStore.ColorUtils(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$UncloseableOutputStream;", "Ljava/io/OutputStream;", "Ljava/io/FileOutputStream;", "p0", "<init>", "(Ljava/io/FileOutputStream;)V", "", "close", "()V", "flush", "", "write", "([B)V", "", "p1", "p2", "([BII)V", "(I)V", "IsEnabledMessageCompanion", "Ljava/io/FileOutputStream;", "IsEnabledMessage"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class UncloseableOutputStream extends OutputStream {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final FileOutputStream IsEnabledMessage;

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        public UncloseableOutputStream(FileOutputStream fileOutputStream) {
            Intrinsics.checkNotNullParameter(fileOutputStream, "");
            this.IsEnabledMessage = fileOutputStream;
        }

        @Override // java.io.OutputStream
        public final void write(int p0) throws IOException {
            this.IsEnabledMessage.write(p0);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] p0) throws IOException {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.write(p0);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] p0, int p1, int p2) throws IOException {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.write(p0, p1, p2);
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.IsEnabledMessage.flush();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0006\u001a\u00020\u00018\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Companion;", "", "<init>", "()V", "", "", "ColorUtils", "Ljava/util/Set;", "IsEnabledMessage", "()Ljava/util/Set;", "ColorUtilsCompanion", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Set<String> IsEnabledMessage() {
            return SingleProcessDataStore.ColorUtils;
        }

        public static Object IsEnabledMessageCompanion() {
            return SingleProcessDataStore.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.content.core.DataStore
    public final Flow<T> ColorUtilsCompanion() {
        return this.FlutterError;
    }
}
