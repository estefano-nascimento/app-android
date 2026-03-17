package io.ktor.http;

import com.dynatrace.android.agent.Global;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.ktor.http.parsing.Grammar;
import io.ktor.http.parsing.Parser;
import io.ktor.http.parsing.ParserDslKt;
import io.ktor.http.parsing.PrimitivesKt;
import io.ktor.http.parsing.regex.RegexParserGeneratorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\b\u0010\t\"\u001a\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u0012\u0004\b\r\u0010\t\"\u001a\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u000e\u0010\f\u0012\u0004\b\u000f\u0010\t"}, d2 = {"", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "", "hostIsIp", "(Ljava/lang/String;)Z", "Lio/ktor/http/parsing/Parser;", "IP_PARSER", "Lio/ktor/http/parsing/Parser;", "getIP_PARSER$annotations", "()V", "Lio/ktor/http/parsing/Grammar;", "IPv4address", "Lio/ktor/http/parsing/Grammar;", "getIPv4address$annotations", "IPv6address", "getIPv6address$annotations"}, k = 2, mv = {1, 4, 1})
public final class IpParserKt {
    private static final Parser IP_PARSER;
    private static final Grammar IPv4address;
    private static final Grammar IPv6address;

    private static /* synthetic */ void getIP_PARSER$annotations() {
    }

    private static /* synthetic */ void getIPv4address$annotations() {
    }

    private static /* synthetic */ void getIPv6address$annotations() {
    }

    public static final boolean hostIsIp(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return IP_PARSER.match(str);
    }

    static {
        Grammar grammarThen = ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(PrimitivesKt.getDigits(), "."), PrimitivesKt.getDigits()), "."), PrimitivesKt.getDigits()), "."), PrimitivesKt.getDigits());
        IPv4address = grammarThen;
        Grammar grammarThen2 = ParserDslKt.then(ParserDslKt.then("[", ParserDslKt.atLeastOne(ParserDslKt.or(PrimitivesKt.getHex(), Global.COLON))), "]");
        IPv6address = grammarThen2;
        IP_PARSER = RegexParserGeneratorKt.buildRegexParser(ParserDslKt.or(grammarThen, grammarThen2));
    }
}
