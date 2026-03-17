package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.InvalidationResult;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeOwner;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotTableKt;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.collection.IdentityArraySet;
import java.util.Collection;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/SlotWriter;", "p0", "Landroidx/compose/runtime/Applier;", "", "p1", "", "p2", "", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/Applier;I)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OperationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsEnabledMessageCompanion(SlotWriter slotWriter, Applier<Object> applier, int i) {
        while (!slotWriter.ToggleMessage(i)) {
            slotWriter.Messages_gKt();
            if (slotWriter.WakelockPlusApi(slotWriter.WakelockPlusApiCompanioncodec2)) {
                applier.WakelockPlusApi();
            }
            slotWriter.IsEnabledMessage();
        }
    }

    public static final /* synthetic */ int FlutterError(SlotWriter slotWriter, Anchor anchor, Applier applier) {
        int length = anchor.ColorUtilsCompanion;
        if (length < 0) {
            length += (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage;
        }
        if (slotWriter.IsEnabledMessage < length) {
            IsEnabledMessageCompanion(slotWriter, applier, length);
            int i = slotWriter.IsEnabledMessage;
            int iFlutterError = slotWriter.WakelockPlusApiCompanioncodec2;
            while (iFlutterError >= 0 && !slotWriter.WakelockPlusApi(iFlutterError)) {
                iFlutterError = slotWriter.FlutterError(slotWriter.ToggleMessageCompanion, iFlutterError);
            }
            int iWakelockPlusApiCompanion = iFlutterError + 1;
            int iToggleMessage = 0;
            while (iWakelockPlusApiCompanion < i) {
                if (slotWriter.ColorUtilsCompanion(i, iWakelockPlusApiCompanion)) {
                    if (slotWriter.WakelockPlusApi(iWakelockPlusApiCompanion)) {
                        iToggleMessage = 0;
                    }
                    iWakelockPlusApiCompanion++;
                } else {
                    iToggleMessage += slotWriter.WakelockPlusApi(iWakelockPlusApiCompanion) ? 1 : slotWriter.WakelockPlusApiCompanionExternalSyntheticLambda1(iWakelockPlusApiCompanion);
                    iWakelockPlusApiCompanion += slotWriter.WakelockPlusApiCompanion(iWakelockPlusApiCompanion);
                }
            }
            while (slotWriter.IsEnabledMessage < length) {
                if (slotWriter.ColorUtilsCompanion(length, slotWriter.IsEnabledMessage)) {
                    int i2 = slotWriter.IsEnabledMessage;
                    if (i2 < slotWriter.ColorUtilsCompanion) {
                        int[] iArr = slotWriter.ToggleMessageCompanion;
                        if (i2 >= slotWriter.WakelockPlusApiCompanion) {
                            i2 += slotWriter.ToggleMessage;
                        }
                        if (SlotTableKt.Messages_gKt(iArr, i2)) {
                            applier.ColorUtils(slotWriter.WakelockPlusApiCompanionExternalSyntheticLambda0(slotWriter.IsEnabledMessage));
                            iToggleMessage = 0;
                        }
                    }
                    slotWriter.ArtificialStackFrames();
                } else {
                    iToggleMessage += slotWriter.ToggleMessage();
                }
            }
            if (slotWriter.IsEnabledMessage == length) {
                return iToggleMessage;
            }
            ComposerKt.IsEnabledMessage("Check failed".toString());
            throw new KotlinNothingValueException();
        }
        ComposerKt.IsEnabledMessage("Check failed".toString());
        throw new KotlinNothingValueException();
    }

    public static final /* synthetic */ void ColorUtils(final ControlledComposition controlledComposition, CompositionContext compositionContext, final MovableContentStateReference movableContentStateReference, SlotWriter slotWriter) {
        SlotTable slotTable = new SlotTable();
        SlotWriter slotWriterColorUtils = slotTable.ColorUtils();
        try {
            slotWriterColorUtils.ColorUtils();
            slotWriterColorUtils.ColorUtilsCompanion(126665345, (Object) movableContentStateReference.IsEnabledMessageCompanion(), false, Composer.Companion.ColorUtils);
            SlotWriter.WakelockPlusApiCompanionExternalSyntheticLambda1(slotWriterColorUtils);
            Object wakelockPlusApi = movableContentStateReference.getWakelockPlusApi();
            slotWriterColorUtils.WakelockPlusApi();
            slotWriterColorUtils.ColorUtils(wakelockPlusApi);
            Anchor isEnabledMessage = movableContentStateReference.getIsEnabledMessage();
            if (slotWriterColorUtils.WakelockPlusApiCodec <= 0) {
                ComposerKt.IsEnabledMessage("Check failed".toString());
                throw new KotlinNothingValueException();
            }
            if (slotWriter.WakelockPlusApiCodec == 0) {
                if (isEnabledMessage.ColorUtilsCompanion != Integer.MIN_VALUE) {
                    int length = isEnabledMessage.ColorUtilsCompanion;
                    if (length < 0) {
                        length += (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage;
                    }
                    boolean z = true;
                    int i = length + 1;
                    int i2 = slotWriter.IsEnabledMessage;
                    if (i2 <= i && i < slotWriter.ColorUtilsCompanion) {
                        int iFlutterError = slotWriter.FlutterError(slotWriter.ToggleMessageCompanion, i);
                        int iWakelockPlusApiCompanion = slotWriter.WakelockPlusApiCompanion(i);
                        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = slotWriter.WakelockPlusApi(i) ? 1 : slotWriter.WakelockPlusApiCompanionExternalSyntheticLambda1(i);
                        SlotWriter.Companion companion = SlotWriter.INSTANCE;
                        List listColorUtilsCompanion = SlotWriter.Companion.ColorUtilsCompanion(slotWriter, i, slotWriterColorUtils, false);
                        slotWriter.ColorUtils(iFlutterError);
                        if (iWakelockPlusApiCompanionExternalSyntheticLambda1 <= 0) {
                            z = false;
                        }
                        while (iFlutterError >= i2) {
                            int i3 = iFlutterError >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + iFlutterError : iFlutterError;
                            int[] iArr = slotWriter.ToggleMessageCompanion;
                            SlotTableKt.ColorUtils(iArr, i3, SlotTableKt.WakelockPlusApi(iArr, i3) - iWakelockPlusApiCompanion);
                            if (z) {
                                if (SlotTableKt.Messages_gKt(slotWriter.ToggleMessageCompanion, i3)) {
                                    z = false;
                                } else {
                                    int[] iArr2 = slotWriter.ToggleMessageCompanion;
                                    SlotTableKt.FlutterError(iArr2, i3, SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(iArr2, i3) - iWakelockPlusApiCompanionExternalSyntheticLambda1);
                                }
                            }
                            iFlutterError = slotWriter.FlutterError(slotWriter.ToggleMessageCompanion, iFlutterError);
                        }
                        if (z) {
                            if (slotWriter.ArtificialStackFrames >= iWakelockPlusApiCompanionExternalSyntheticLambda1) {
                                slotWriter.ArtificialStackFrames -= iWakelockPlusApiCompanionExternalSyntheticLambda1;
                            } else {
                                ComposerKt.IsEnabledMessage("Check failed".toString());
                                throw new KotlinNothingValueException();
                            }
                        }
                        slotWriterColorUtils.ToggleMessage();
                        slotWriterColorUtils.IsEnabledMessage();
                        slotWriterColorUtils.ColorUtilsCompanion();
                        slotWriterColorUtils.IsEnabledMessageCompanion();
                        MovableContentState movableContentState = new MovableContentState(slotTable);
                        RecomposeScopeImpl.Companion companion2 = RecomposeScopeImpl.INSTANCE;
                        if (RecomposeScopeImpl.Companion.IsEnabledMessage(slotTable, listColorUtilsCompanion)) {
                            RecomposeScopeOwner recomposeScopeOwner = new RecomposeScopeOwner() { // from class: androidx.compose.runtime.changelist.OperationKt$releaseMovableGroupAtCurrent$movableContentRecomposeScopeOwner$1
                                @Override // androidx.compose.runtime.RecomposeScopeOwner
                                public final void ArtificialStackFrames() {
                                }

                                @Override // androidx.compose.runtime.RecomposeScopeOwner
                                public final void FlutterError(Object p0) {
                                }

                                @Override // androidx.compose.runtime.RecomposeScopeOwner
                                public final InvalidationResult FlutterError(RecomposeScopeImpl p0, Object p1) {
                                    InvalidationResult invalidationResultFlutterError;
                                    ControlledComposition controlledComposition2 = controlledComposition;
                                    IdentityArraySet identityArraySet = null;
                                    RecomposeScopeOwner recomposeScopeOwner2 = controlledComposition2 instanceof RecomposeScopeOwner ? (RecomposeScopeOwner) controlledComposition2 : null;
                                    if (recomposeScopeOwner2 == null || (invalidationResultFlutterError = recomposeScopeOwner2.FlutterError(p0, p1)) == null) {
                                        invalidationResultFlutterError = InvalidationResult.IGNORED;
                                    }
                                    if (invalidationResultFlutterError != InvalidationResult.IGNORED) {
                                        return invalidationResultFlutterError;
                                    }
                                    MovableContentStateReference movableContentStateReference2 = movableContentStateReference;
                                    List<Pair<RecomposeScopeImpl, IdentityArraySet<Object>>> list = movableContentStateReference2.IsEnabledMessageCompanion;
                                    if (p1 != null) {
                                        identityArraySet = new IdentityArraySet();
                                        identityArraySet.add(identityArraySet);
                                    }
                                    movableContentStateReference2.IsEnabledMessageCompanion = CollectionsKt.plus((Collection<? extends Pair>) list, TuplesKt.to(p0, identityArraySet));
                                    return InvalidationResult.SCHEDULED;
                                }
                            };
                            slotWriterColorUtils = slotTable.ColorUtils();
                            try {
                                RecomposeScopeImpl.Companion companion3 = RecomposeScopeImpl.INSTANCE;
                                RecomposeScopeImpl.Companion.IsEnabledMessageCompanion(slotWriterColorUtils, listColorUtilsCompanion, recomposeScopeOwner);
                                Unit unit = Unit.INSTANCE;
                            } finally {
                            }
                        }
                        compositionContext.FlutterError(movableContentStateReference, movableContentState);
                        return;
                    }
                    ComposerKt.IsEnabledMessage("Check failed".toString());
                    throw new KotlinNothingValueException();
                }
                ComposerKt.IsEnabledMessage("Check failed".toString());
                throw new KotlinNothingValueException();
            }
            ComposerKt.IsEnabledMessage("Check failed".toString());
            throw new KotlinNothingValueException();
        } finally {
        }
    }
}
