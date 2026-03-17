package com.dynatrace.android.agent.cookie;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.data.Session;

/* JADX INFO: loaded from: classes.dex */
class CookieProducer {
    CookieProducer() {
    }

    String createAdkCookie(Session session, String str) {
        return session.visitorId + Global.UNDERSCORE + session.sessionId + Global.HYPHEN + session.sequenceNumber + Global.UNDERSCORE + str + "_m";
    }

    String createAdkSettingsCookie(Session session) {
        StringBuilder sb = new StringBuilder("v_4_ol_");
        if (!session.isConfigurationApplied()) {
            sb.append("2");
        } else if (!session.isActive()) {
            sb.append("1");
        } else {
            sb.append("0_mul_");
            sb.append(session.multiplicity);
        }
        sb.append("_prv_");
        int i = AnonymousClass1.$SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel[session.getPrivacyRules().getPrivacySettings().getDataCollectionLevel().ordinal()];
        if (i == 1) {
            sb.append("3");
        } else if (i == 2) {
            sb.append("4");
        } else {
            sb.append("2");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.dynatrace.android.agent.cookie.CookieProducer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel;

        static {
            int[] iArr = new int[DataCollectionLevel.values().length];
            $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel = iArr;
            try {
                iArr[DataCollectionLevel.PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel[DataCollectionLevel.USER_BEHAVIOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel[DataCollectionLevel.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    String createDtCookie(long j, long j2) {
        return j + Global.UNDERSCORE + j2;
    }
}
