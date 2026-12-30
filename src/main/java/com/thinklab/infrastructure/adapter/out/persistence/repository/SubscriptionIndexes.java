package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.domain.model.Subscription;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;
import org.bson.Document;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). An organisation has at most one current subscription, and
 * any number of cancelled ones, which are its history (ADR-031).
 */
@Singleton
public class SubscriptionIndexes implements DeclaredIndexes {

    static final String CURRENT = "organisationId_1_current";

    @Override
    public String collection() {
        return SubscriptionMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId"),
                        new IndexOptions().name(CURRENT)
                                .unique(true).partialFilterExpression(new Document("status", new Document("$in", Subscription.CURRENT.stream().map(Enum::name).toList())))));
    }
}
