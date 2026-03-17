package androidx.paging;

import androidx.paging.AsyncPagedListDiffer;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "", "run", "()V"}, k = 3, mv = {1, 4, 2})
final class AsyncPagedListDiffer$submitList$2 implements Runnable {
    final /* synthetic */ PagedList $ColorUtils;
    final /* synthetic */ PagedList $ColorUtilsCompanion;
    final /* synthetic */ RecordingCallback $FlutterError;
    final /* synthetic */ PagedList $IsEnabledMessage;
    final /* synthetic */ Runnable $IsEnabledMessageCompanion;
    final /* synthetic */ int $Messages_gKt;
    final /* synthetic */ AsyncPagedListDiffer WakelockPlusApiCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        NullPaddedList nullPaddedList = this.$ColorUtilsCompanion.WakelockPlusApi;
        NullPaddedList nullPaddedList2 = this.$IsEnabledMessage.WakelockPlusApi;
        DiffUtil.ItemCallback<T> itemCallback = this.WakelockPlusApiCompanion.FlutterError().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(itemCallback, "");
        final NullPaddedDiffResult nullPaddedDiffResultColorUtilsCompanion = NullPaddedListDiffHelperKt.ColorUtilsCompanion(nullPaddedList, nullPaddedList2, itemCallback);
        this.WakelockPlusApiCompanion.IsEnabledMessage.execute(new Runnable() { // from class: androidx.paging.AsyncPagedListDiffer$submitList$2.1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public final void run() {
                if (AsyncPagedListDiffer$submitList$2.this.WakelockPlusApiCompanion.Messages_gKt == AsyncPagedListDiffer$submitList$2.this.$Messages_gKt) {
                    AsyncPagedListDiffer asyncPagedListDiffer = AsyncPagedListDiffer$submitList$2.this.WakelockPlusApiCompanion;
                    PagedList<T> pagedList = AsyncPagedListDiffer$submitList$2.this.$ColorUtils;
                    PagedList pagedList2 = AsyncPagedListDiffer$submitList$2.this.$IsEnabledMessage;
                    NullPaddedDiffResult nullPaddedDiffResult = nullPaddedDiffResultColorUtilsCompanion;
                    RecordingCallback recordingCallback = AsyncPagedListDiffer$submitList$2.this.$FlutterError;
                    PagedStorage<T> pagedStorage = AsyncPagedListDiffer$submitList$2.this.$ColorUtilsCompanion.WakelockPlusApi;
                    int i = pagedStorage.Messages_gKt + pagedStorage.IsEnabledMessageCompanion;
                    Runnable runnable = AsyncPagedListDiffer$submitList$2.this.$IsEnabledMessageCompanion;
                    Intrinsics.checkNotNullParameter(pagedList, "");
                    Intrinsics.checkNotNullParameter(pagedList2, "");
                    Intrinsics.checkNotNullParameter(nullPaddedDiffResult, "");
                    Intrinsics.checkNotNullParameter(recordingCallback, "");
                    PagedList<T> pagedList3 = asyncPagedListDiffer.ToggleMessageCompanion;
                    if (pagedList3 == 0 || asyncPagedListDiffer.WakelockPlusApiCompanion != null) {
                        throw new IllegalStateException("must be in snapshot state to apply diff");
                    }
                    asyncPagedListDiffer.WakelockPlusApiCompanion = pagedList;
                    Function2<? super LoadType, ? super LoadState, Unit> function2 = (Function2) asyncPagedListDiffer.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNullParameter(function2, "");
                    CollectionsKt.removeAll((List) pagedList.IsEnabledMessageCompanion, (Function1) new Function1<WeakReference<Function2<? super LoadType, ? super LoadState, ? extends Unit>>, Boolean>() { // from class: androidx.paging.PagedList$addWeakLoadStateListener$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Boolean invoke(WeakReference<Function2<? super LoadType, ? super LoadState, ? extends Unit>> weakReference) {
                            return Boolean.valueOf(ColorUtils(weakReference));
                        }

                        public final boolean ColorUtils(WeakReference<Function2<LoadType, LoadState, Unit>> weakReference) {
                            Intrinsics.checkNotNullParameter(weakReference, "");
                            return weakReference.get() == null;
                        }
                    });
                    pagedList.IsEnabledMessageCompanion.add(new WeakReference<>(function2));
                    pagedList.FlutterError(function2);
                    asyncPagedListDiffer.ToggleMessageCompanion = null;
                    NullPaddedList nullPaddedList3 = pagedList3.WakelockPlusApi;
                    ListUpdateCallback listUpdateCallback = asyncPagedListDiffer.ToggleMessage;
                    if (listUpdateCallback == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    }
                    NullPaddedListDiffHelperKt.ColorUtils(nullPaddedList3, listUpdateCallback, pagedList2.WakelockPlusApi, nullPaddedDiffResult);
                    PagedList.Callback callback = asyncPagedListDiffer.WakelockPlusApi;
                    Intrinsics.checkNotNullParameter(callback, "");
                    IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, recordingCallback.ColorUtilsCompanion.size()), 3);
                    int first = intProgressionStep.getFirst();
                    int last = intProgressionStep.getLast();
                    int step = intProgressionStep.getStep();
                    int i2 = 1;
                    if (step < 0 ? first >= last : first <= last) {
                        while (true) {
                            int iIntValue = recordingCallback.ColorUtilsCompanion.get(first).intValue();
                            if (iIntValue == 0) {
                                callback.IsEnabledMessageCompanion(recordingCallback.ColorUtilsCompanion.get(first + 1).intValue(), recordingCallback.ColorUtilsCompanion.get(first + 2).intValue());
                            } else if (iIntValue == i2) {
                                callback.FlutterError(recordingCallback.ColorUtilsCompanion.get(first + 1).intValue(), recordingCallback.ColorUtilsCompanion.get(first + 2).intValue());
                            } else if (iIntValue == 2) {
                                callback.IsEnabledMessage(recordingCallback.ColorUtilsCompanion.get(first + 1).intValue(), recordingCallback.ColorUtilsCompanion.get(first + 2).intValue());
                            } else {
                                throw new IllegalStateException("Unexpected recording value");
                            }
                            if (first == last) {
                                break;
                            }
                            first += step;
                            i2 = 1;
                        }
                    }
                    recordingCallback.ColorUtilsCompanion.clear();
                    PagedList.Callback callback2 = asyncPagedListDiffer.WakelockPlusApi;
                    Intrinsics.checkNotNullParameter(callback2, "");
                    CollectionsKt.removeAll((List) pagedList.FlutterError, (Function1) new Function1<WeakReference<PagedList.Callback>, Boolean>() { // from class: androidx.paging.PagedList$addWeakCallback$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Boolean invoke(WeakReference<PagedList.Callback> weakReference) {
                            return Boolean.valueOf(IsEnabledMessageCompanion(weakReference));
                        }

                        public final boolean IsEnabledMessageCompanion(WeakReference<PagedList.Callback> weakReference) {
                            Intrinsics.checkNotNullParameter(weakReference, "");
                            return weakReference.get() == null;
                        }
                    });
                    pagedList.FlutterError.add(new WeakReference<>(callback2));
                    if (!pagedList.isEmpty()) {
                        int iCoerceIn = RangesKt.coerceIn(NullPaddedListDiffHelperKt.ColorUtils((NullPaddedList<?>) pagedList3.WakelockPlusApi, nullPaddedDiffResult, (NullPaddedList<?>) pagedList2.WakelockPlusApi, i), 0, pagedList.size() - 1);
                        if (iCoerceIn >= 0 && iCoerceIn < pagedList.size()) {
                            PagedStorage<T> pagedStorage2 = pagedList.WakelockPlusApi;
                            pagedStorage2.IsEnabledMessageCompanion = RangesKt.coerceIn(iCoerceIn - pagedStorage2.Messages_gKt, 0, pagedStorage2.ToggleMessageCompanion - 1);
                            pagedList.IsEnabledMessage(iCoerceIn);
                        } else {
                            StringBuilder sb = new StringBuilder("Index: ");
                            sb.append(iCoerceIn);
                            sb.append(", Size: ");
                            sb.append(pagedList.size());
                            throw new IndexOutOfBoundsException(sb.toString());
                        }
                    }
                    AbstractCollection abstractCollection = asyncPagedListDiffer.WakelockPlusApiCompanion;
                    Iterator it = asyncPagedListDiffer.ColorUtilsCompanion.iterator();
                    while (it.hasNext()) {
                        ((AsyncPagedListDiffer.PagedListListener) it.next()).ColorUtilsCompanion(pagedList3, abstractCollection);
                    }
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            }
        });
    }
}
