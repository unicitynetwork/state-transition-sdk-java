package org.unicitylabs.sdk.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.unicitylabs.sdk.serializer.json.JsonSerializationException;

class BlockHeightResponseTest {

  @Test
  void unknownFieldsAreIgnored() {
    assertEquals(123L, BlockHeightResponse.fromJson("{\"blockNumber\":\"123\","
        + "\"commitments\":{\"count\":\"4021\",\"countedThroughBlock\":\"122\"}}").getBlockNumber());
  }

  @Test
  void theBlockNumberIsRequired() {
    assertThrows(JsonSerializationException.class, () -> BlockHeightResponse.fromJson("{}"));
  }

  @Test
  void aNullBlockNumberMeansNoFinalizedBlockYet() {
    assertEquals(0L, BlockHeightResponse.fromJson("{\"blockNumber\":null}").getBlockNumber());
  }
}
