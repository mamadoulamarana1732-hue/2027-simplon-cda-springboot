package fr.simplon.domedespuys.event_listener;

import fr.simplon.domedespuys.entities.SluggerInterface;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;


@Component
@AllArgsConstructor
public class SluggerEventListener implements PreInsertEventListener, PreUpdateEventListener {

    private Slugger slugger;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        Object entity = event.getEntity();
        if (entity instanceof SluggerInterface newEntity) {
            String slug = this.slugger.slugify(newEntity.getFields());
            newEntity.setSlug(slug);
        }
        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        Object entity = event.getEntity();
        if (entity instanceof SluggerInterface newEntity) {
            String slug = this.slugger.slugify(newEntity.getFields());
            newEntity.setSlug(slug);
        }
        return false;
    }
}
