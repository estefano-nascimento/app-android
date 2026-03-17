package io.ktor.http.parsing;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0004¢\u0006\u0004\b\b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00040\rH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u000f\u001a\u00020\u000e*\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u0014\u0010\u000f\u001a\u00020\u000e*\u00020\nH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lio/ktor/http/parsing/GrammarBuilder;", "", "<init>", "()V", "Lio/ktor/http/parsing/Grammar;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lio/ktor/http/parsing/Grammar;", "grammar", "then", "(Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/GrammarBuilder;", "", "value", "(Ljava/lang/String;)Lio/ktor/http/parsing/GrammarBuilder;", "Lkotlin/Function0;", "", "unaryPlus", "(Lkotlin/jvm/functions/Function0;)V", "(Lio/ktor/http/parsing/Grammar;)V", "(Ljava/lang/String;)V", "", "grammars", "Ljava/util/List;"}, k = 1, mv = {1, 4, 1})
public final class GrammarBuilder {
    private final List<Grammar> grammars = new ArrayList();

    public final GrammarBuilder then(Grammar grammar) {
        Intrinsics.checkNotNullParameter(grammar, "");
        this.grammars.add(grammar);
        return this;
    }

    public final GrammarBuilder then(String value) {
        Intrinsics.checkNotNullParameter(value, "");
        this.grammars.add(new StringGrammar(value));
        return this;
    }

    public final void unaryPlus(Function0<? extends Grammar> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.grammars.add(function0.invoke());
    }

    public final void unaryPlus(Grammar grammar) {
        Intrinsics.checkNotNullParameter(grammar, "");
        this.grammars.add(grammar);
    }

    public final void unaryPlus(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.grammars.add(new StringGrammar(str));
    }

    public final Grammar build() {
        return (Grammar) (this.grammars.size() == 1 ? CollectionsKt.first((List) this.grammars) : new SequenceGrammar(this.grammars));
    }
}
