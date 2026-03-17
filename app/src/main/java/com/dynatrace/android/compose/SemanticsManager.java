package com.dynatrace.android.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsModifier;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.AnnotatedString;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.api.compose.SemanticsExtensionKt;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%"}, d2 = {"Lcom/dynatrace/android/compose/SemanticsManager;", "", "<init>", "()V", "", "fetchNameAndClear", "()Ljava/lang/String;", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", ConfigurationDownloader.CONFIG_CACHE_NAME, "fetchNameForDescriptionProperty", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Ljava/lang/String;", "fetchNameForDtProperty", "fetchNameForTextProperty", "fetchRole", "()Ljava/lang/Object;", "semantics", "fetchSemanticsName", "Landroidx/compose/ui/Modifier;", "modifier", "fetchSemanticsNameFromModifier", "(Landroidx/compose/ui/Modifier;)Ljava/lang/String;", "Landroidx/compose/ui/input/pointer/PointerEvent;", "event", "Landroidx/compose/ui/input/pointer/PointerEventPass;", StateEvent.ActionValue.STAGE_PASS, "", "isFinalReleaseActionState", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;)Z", "isReleaseActionState", "(Landroidx/compose/ui/input/pointer/PointerEvent;)Z", "TAG", "Ljava/lang/String;", "configuration", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "getConfiguration", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "setConfiguration", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)V"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SemanticsManager {
    public static final SemanticsManager INSTANCE = new SemanticsManager();
    private static final String TAG = Global.LOG_PREFIX + "SemanticsManager";
    private static SemanticsConfiguration configuration;

    public final SemanticsConfiguration getConfiguration() {
        return configuration;
    }

    public final void setConfiguration(SemanticsConfiguration semanticsConfiguration) {
        configuration = semanticsConfiguration;
    }

    private SemanticsManager() {
    }

    public final Object fetchRole() {
        SemanticsConfiguration semanticsConfiguration = configuration;
        if (semanticsConfiguration != null) {
            return (Role) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfiguration, SemanticsProperties.INSTANCE.ICustomTabsCallback_Parcel());
        }
        return null;
    }

    public final String fetchNameAndClear() {
        String str;
        if (Global.DEBUG) {
            if (configuration == null) {
                str = "onUA: no SemanticsConfiguration value available";
            } else {
                str = "onUA: " + configuration;
            }
            Utility.zlogD(TAG, str);
        }
        SemanticsConfiguration semanticsConfiguration = configuration;
        String strFetchSemanticsName = semanticsConfiguration != null ? INSTANCE.fetchSemanticsName(semanticsConfiguration) : null;
        configuration = null;
        return strFetchSemanticsName;
    }

    public final String fetchSemanticsNameFromModifier(Modifier modifier) {
        final SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        if (modifier != null) {
            modifier.ColorUtils(Unit.INSTANCE, new Function2<Unit, Modifier.Element, Unit>() { // from class: com.dynatrace.android.compose.SemanticsManager.fetchSemanticsNameFromModifier.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* bridge */ /* synthetic */ Unit invoke(Unit unit, Modifier.Element element) {
                    invoke2(unit, element);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Unit unit, Modifier.Element element) {
                    Intrinsics.checkNotNullParameter(unit, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(element, "element");
                    if (element instanceof SemanticsModifier) {
                        SemanticsModifier semanticsModifier = (SemanticsModifier) element;
                        String str = (String) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsModifier.ColorUtils(), SemanticsExtensionKt.getDtActionName());
                        if (str != null) {
                            semanticsConfiguration.ColorUtilsCompanion(SemanticsExtensionKt.getDtActionName(), str);
                        }
                        List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsModifier.ColorUtils(), SemanticsProperties.INSTANCE.IsEnabledMessageCompanion());
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        List list2 = (List) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsModifier.ColorUtils(), SemanticsProperties.INSTANCE.IEngagementSignalsCallback());
                        if (list2 != null) {
                            arrayList2.addAll(list2);
                        }
                    }
                }
            });
        }
        semanticsConfiguration.ColorUtilsCompanion(SemanticsProperties.INSTANCE.IsEnabledMessageCompanion(), arrayList);
        semanticsConfiguration.ColorUtilsCompanion(SemanticsProperties.INSTANCE.IEngagementSignalsCallback(), arrayList2);
        return fetchSemanticsName(semanticsConfiguration);
    }

    private final String fetchSemanticsName(SemanticsConfiguration semantics) {
        if (semantics.IsEnabledMessageCompanion(SemanticsExtensionKt.getDtActionName())) {
            return fetchNameForDtProperty(semantics);
        }
        if (semantics.IsEnabledMessageCompanion(SemanticsProperties.INSTANCE.IsEnabledMessageCompanion())) {
            return fetchNameForDescriptionProperty(semantics);
        }
        if (semantics.IsEnabledMessageCompanion(SemanticsProperties.INSTANCE.IEngagementSignalsCallback())) {
            return fetchNameForTextProperty(semantics);
        }
        return null;
    }

    public final boolean isReleaseActionState(PointerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return PointerEventType.ColorUtils(event.getColorUtils(), PointerEventType.INSTANCE.IsEnabledMessageCompanion());
    }

    public final boolean isFinalReleaseActionState(PointerEvent event, PointerEventPass pass) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pass, "pass");
        return PointerEventType.ColorUtils(event.getColorUtils(), PointerEventType.INSTANCE.IsEnabledMessageCompanion()) && pass.ordinal() == PointerEventPass.Final.ordinal();
    }

    private final String fetchNameForDtProperty(SemanticsConfiguration config) {
        String str = (String) SemanticsConfigurationKt.ColorUtilsCompanion(config, SemanticsExtensionKt.getDtActionName());
        if (str != null) {
            String strFetchNameForDescriptionProperty = str;
            if (strFetchNameForDescriptionProperty.length() == 0) {
                strFetchNameForDescriptionProperty = INSTANCE.fetchNameForDescriptionProperty(config);
            }
            String str2 = strFetchNameForDescriptionProperty;
            if (str2 != null) {
                return str2;
            }
        }
        return fetchNameForDescriptionProperty(config);
    }

    private final String fetchNameForDescriptionProperty(SemanticsConfiguration config) {
        Object next;
        List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(config, SemanticsProperties.INSTANCE.IsEnabledMessageCompanion());
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((String) next).length() > 0) {
                    break;
                }
            }
            String strFetchNameForTextProperty = (String) next;
            if (strFetchNameForTextProperty == null) {
                strFetchNameForTextProperty = INSTANCE.fetchNameForTextProperty(config);
            }
            if (strFetchNameForTextProperty != null) {
                return strFetchNameForTextProperty;
            }
        }
        return fetchNameForTextProperty(config);
    }

    private final String fetchNameForTextProperty(SemanticsConfiguration config) {
        Object next;
        List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(config, SemanticsProperties.INSTANCE.IEngagementSignalsCallback());
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((AnnotatedString) next).getColorUtils().length() > 0) {
                break;
            }
        }
        AnnotatedString annotatedString = (AnnotatedString) next;
        if (annotatedString != null) {
            return annotatedString.getColorUtils();
        }
        return null;
    }
}
