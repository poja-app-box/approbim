package school.hei.fm.endpoint.event.consumer.model;

import school.hei.fm.PojaGenerated;
import school.hei.fm.endpoint.event.model.PojaEvent;

@PojaGenerated
public record TypedEvent(String typeName, PojaEvent payload) {}
