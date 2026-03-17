package androidx.compose.ui.platform.accessibility;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.CollectionItemInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\f"}, d2 = {"", "Landroidx/compose/ui/semantics/SemanticsNode;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Z", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "p1", "", "FlutterError", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "ColorUtilsCompanion", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CollectionInfo_androidKt {
    private static final boolean IsEnabledMessageCompanion(List<SemanticsNode> list) {
        ArrayList arrayListEmptyList;
        long j;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() == 0 || list.size() == 1) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            arrayListEmptyList = new ArrayList();
            SemanticsNode semanticsNode = list.get(0);
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i = 0;
            while (i < lastIndex) {
                i++;
                SemanticsNode semanticsNode2 = list.get(i);
                SemanticsNode semanticsNode3 = semanticsNode2;
                SemanticsNode semanticsNode4 = semanticsNode;
                arrayListEmptyList.add(Offset.ColorUtilsCompanion(OffsetKt.ColorUtils(Math.abs(Offset.ToggleMessage(semanticsNode4.ColorUtils().FlutterError()) - Offset.ToggleMessage(semanticsNode3.ColorUtils().FlutterError())), Math.abs(Offset.Messages_gKt(semanticsNode4.ColorUtils().FlutterError()) - Offset.Messages_gKt(semanticsNode3.ColorUtils().FlutterError())))));
                semanticsNode = semanticsNode2;
            }
        }
        if (arrayListEmptyList.size() != 1) {
            if (arrayListEmptyList.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objFirst = CollectionsKt.first((List<? extends Object>) arrayListEmptyList);
            int lastIndex2 = CollectionsKt.getLastIndex(arrayListEmptyList);
            if (lastIndex2 > 0) {
                int i2 = 1;
                while (true) {
                    objFirst = Offset.ColorUtilsCompanion(Offset.ColorUtils(((Offset) objFirst).ColorUtils, ((Offset) arrayListEmptyList.get(i2)).ColorUtils));
                    if (i2 == lastIndex2) {
                        break;
                    }
                    i2++;
                }
            }
            j = ((Offset) objFirst).ColorUtils;
        } else {
            j = ((Offset) CollectionsKt.first(arrayListEmptyList)).ColorUtils;
        }
        return Offset.IsEnabledMessage(j) < Offset.IsEnabledMessageCompanion(j);
    }

    public static final boolean FlutterError(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfigurationFlutterError;
        SemanticsConfiguration semanticsConfigurationFlutterError2;
        if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            semanticsNode.FlutterError(semanticsConfigurationFlutterError);
        } else {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError, SemanticsProperties.IsEnabledMessage()) == null) {
            if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                semanticsConfigurationFlutterError2 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                semanticsNode.FlutterError(semanticsConfigurationFlutterError2);
            } else {
                semanticsConfigurationFlutterError2 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            if (SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError2, SemanticsProperties.ICustomTabsCallbackStub()) == null) {
                return false;
            }
        }
        return true;
    }

    public static final void FlutterError(SemanticsNode semanticsNode, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        SemanticsConfiguration semanticsConfigurationFlutterError;
        SemanticsConfiguration semanticsConfigurationFlutterError2;
        SemanticsConfiguration semanticsConfigurationFlutterError3;
        if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            semanticsNode.FlutterError(semanticsConfigurationFlutterError);
        } else {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        CollectionInfo collectionInfo = (CollectionInfo) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError, SemanticsProperties.IsEnabledMessage());
        if (collectionInfo != null) {
            accessibilityNodeInfoCompat.ColorUtils(AccessibilityNodeInfoCompat.CollectionInfoCompat.IsEnabledMessage(collectionInfo.getIsEnabledMessageCompanion(), collectionInfo.getColorUtils(), false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError2 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            semanticsNode.FlutterError(semanticsConfigurationFlutterError2);
        } else {
            semanticsConfigurationFlutterError2 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
        if (SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError2, SemanticsProperties.ICustomTabsCallbackStub()) != null) {
            List<SemanticsNode> listIsEnabledMessage = semanticsNode.IsEnabledMessage(false, true);
            int size = listIsEnabledMessage.size();
            for (int i = 0; i < size; i++) {
                SemanticsNode semanticsNode2 = listIsEnabledMessage.get(i);
                if (semanticsNode2.Messages_gKt && semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                    semanticsConfigurationFlutterError3 = semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                    semanticsNode2.FlutterError(semanticsConfigurationFlutterError3);
                } else {
                    semanticsConfigurationFlutterError3 = semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
                if (semanticsConfigurationFlutterError3.FlutterError.containsKey(SemanticsProperties.ICustomTabsCallbackStubProxy())) {
                    arrayList.add(semanticsNode2);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(arrayList);
            accessibilityNodeInfoCompat.ColorUtils(AccessibilityNodeInfoCompat.CollectionInfoCompat.IsEnabledMessage(zIsEnabledMessageCompanion ? 1 : arrayList2.size(), zIsEnabledMessageCompanion ? arrayList2.size() : 1, false, 0));
        }
    }

    public static final void ColorUtilsCompanion(SemanticsNode semanticsNode, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        SemanticsConfiguration semanticsConfigurationFlutterError;
        SemanticsConfiguration semanticsConfigurationFlutterError2;
        SemanticsConfiguration semanticsConfigurationFlutterError3;
        SemanticsConfiguration semanticsConfigurationFlutterError4;
        SemanticsConfiguration semanticsConfigurationFlutterError5;
        SemanticsConfiguration semanticsConfigurationFlutterError6;
        SemanticsConfiguration semanticsConfigurationFlutterError7;
        if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            semanticsNode.FlutterError(semanticsConfigurationFlutterError);
        } else {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        CollectionItemInfo collectionItemInfo = (CollectionItemInfo) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError, SemanticsProperties.ColorUtilsCompanion());
        if (collectionItemInfo != null) {
            int isEnabledMessageCompanion = collectionItemInfo.getIsEnabledMessageCompanion();
            int isEnabledMessage = collectionItemInfo.getIsEnabledMessage();
            int colorUtilsCompanion = collectionItemInfo.getColorUtilsCompanion();
            int colorUtils = collectionItemInfo.getColorUtils();
            if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                semanticsConfigurationFlutterError7 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                semanticsNode.FlutterError(semanticsConfigurationFlutterError7);
            } else {
                semanticsConfigurationFlutterError7 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            SemanticsPropertyKey<Boolean> semanticsPropertyKeyICustomTabsCallbackStubProxy = SemanticsProperties.ICustomTabsCallbackStubProxy();
            CollectionInfo_androidKt$toAccessibilityCollectionItemInfo$1 collectionInfo_androidKt$toAccessibilityCollectionItemInfo$1 = new Function0<Boolean>() { // from class: androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$toAccessibilityCollectionItemInfo$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    return Boolean.FALSE;
                }
            };
            Object objInvoke = semanticsConfigurationFlutterError7.FlutterError.get(semanticsPropertyKeyICustomTabsCallbackStubProxy);
            if (objInvoke == null) {
                objInvoke = collectionInfo_androidKt$toAccessibilityCollectionItemInfo$1.invoke();
            }
            accessibilityNodeInfoCompat.FlutterError(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.IsEnabledMessageCompanion(isEnabledMessageCompanion, isEnabledMessage, colorUtilsCompanion, colorUtils, false, ((Boolean) objInvoke).booleanValue()));
        }
        SemanticsNode semanticsNodeWakelockPlusApi = semanticsNode.WakelockPlusApi();
        if (semanticsNodeWakelockPlusApi == null) {
            return;
        }
        if (semanticsNodeWakelockPlusApi.Messages_gKt && semanticsNodeWakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError2 = semanticsNodeWakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            semanticsNodeWakelockPlusApi.FlutterError(semanticsConfigurationFlutterError2);
        } else {
            semanticsConfigurationFlutterError2 = semanticsNodeWakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
        if (SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError2, SemanticsProperties.ICustomTabsCallbackStub()) != null) {
            if (semanticsNodeWakelockPlusApi.Messages_gKt && semanticsNodeWakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                semanticsConfigurationFlutterError3 = semanticsNodeWakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                semanticsNodeWakelockPlusApi.FlutterError(semanticsConfigurationFlutterError3);
            } else {
                semanticsConfigurationFlutterError3 = semanticsNodeWakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            SemanticsProperties semanticsProperties4 = SemanticsProperties.INSTANCE;
            CollectionInfo collectionInfo = (CollectionInfo) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError3, SemanticsProperties.IsEnabledMessage());
            if (collectionInfo == null || (collectionInfo.getIsEnabledMessageCompanion() >= 0 && collectionInfo.getColorUtils() >= 0)) {
                if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                    semanticsConfigurationFlutterError4 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                    semanticsNode.FlutterError(semanticsConfigurationFlutterError4);
                } else {
                    semanticsConfigurationFlutterError4 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                SemanticsProperties semanticsProperties5 = SemanticsProperties.INSTANCE;
                if (semanticsConfigurationFlutterError4.FlutterError.containsKey(SemanticsProperties.ICustomTabsCallbackStubProxy())) {
                    ArrayList arrayList = new ArrayList();
                    List<SemanticsNode> listIsEnabledMessage = semanticsNodeWakelockPlusApi.IsEnabledMessage(false, true);
                    int size = listIsEnabledMessage.size();
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        SemanticsNode semanticsNode2 = listIsEnabledMessage.get(i2);
                        if (semanticsNode2.Messages_gKt && semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            semanticsConfigurationFlutterError6 = semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                            semanticsNode2.FlutterError(semanticsConfigurationFlutterError6);
                        } else {
                            semanticsConfigurationFlutterError6 = semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        }
                        SemanticsProperties semanticsProperties6 = SemanticsProperties.INSTANCE;
                        if (semanticsConfigurationFlutterError6.FlutterError.containsKey(SemanticsProperties.ICustomTabsCallbackStubProxy())) {
                            arrayList.add(semanticsNode2);
                            if (semanticsNode2.getWakelockPlusApiCompanion().ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy < semanticsNode.getWakelockPlusApiCompanion().ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy) {
                                i++;
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(arrayList);
                        int i3 = zIsEnabledMessageCompanion ? 0 : i;
                        int i4 = !zIsEnabledMessageCompanion ? 0 : i;
                        if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            semanticsConfigurationFlutterError5 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                            semanticsNode.FlutterError(semanticsConfigurationFlutterError5);
                        } else {
                            semanticsConfigurationFlutterError5 = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        }
                        SemanticsProperties semanticsProperties7 = SemanticsProperties.INSTANCE;
                        SemanticsPropertyKey<Boolean> semanticsPropertyKeyICustomTabsCallbackStubProxy2 = SemanticsProperties.ICustomTabsCallbackStubProxy();
                        CollectionInfo_androidKt$setCollectionItemInfo$itemInfo$1 collectionInfo_androidKt$setCollectionItemInfo$itemInfo$1 = new Function0<Boolean>() { // from class: androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$setCollectionItemInfo$itemInfo$1
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke() {
                                return Boolean.FALSE;
                            }
                        };
                        Object objInvoke2 = semanticsConfigurationFlutterError5.FlutterError.get(semanticsPropertyKeyICustomTabsCallbackStubProxy2);
                        if (objInvoke2 == null) {
                            objInvoke2 = collectionInfo_androidKt$setCollectionItemInfo$itemInfo$1.invoke();
                        }
                        AccessibilityNodeInfoCompat.CollectionItemInfoCompat collectionItemInfoCompatIsEnabledMessageCompanion = AccessibilityNodeInfoCompat.CollectionItemInfoCompat.IsEnabledMessageCompanion(i3, 1, i4, 1, false, ((Boolean) objInvoke2).booleanValue());
                        if (collectionItemInfoCompatIsEnabledMessageCompanion != null) {
                            accessibilityNodeInfoCompat.FlutterError(collectionItemInfoCompatIsEnabledMessageCompanion);
                        }
                    }
                }
            }
        }
    }
}
