<h1 align="center">Komponentenkatalog</h1>

<p align="center">
  Kleine Social Media Component Library mit Jetpack Compose.
</p>

<p align="center">
  Dieses Projekt sammelt viele einzelne UI-Bausteine, die später in echten Screens wiederverwendet werden können.
</p>

<hr />

<h2>Worum geht's?</h2>

<p>
  Statt direkt eine komplette App zu bauen, liegt hier Fokus auf einzelne Komponenten.
  Also genau auf Bausteine wie Storys, Posts, Profilinfos, Header, Suchleisten oder Message Cards.
</p>

<p>
  Ziel war:
</p>

<ul>
  <li>Compose besser verstehen</li>
  <li>wiederverwendbare UI schreiben</li>
  <li>ein sauberes Theme benutzen</li>
  <li>Previews aktiv nutzen</li>
  <li>Komponenten dokumentieren und strukturiert halten</li>
</ul>

<hr />

<h2>Tech Stack</h2>

<ul>
  <li>Kotlin</li>
  <li>Jetpack Compose</li>
  <li>Material 3</li>
  <li>Android Studio Previews</li>
</ul>

<hr />

<h2>Projektstruktur</h2>

<pre><code>app/src/main/java/de/syntax_institut/komponentenkatalog/
├── MainActivity.kt
└── ui/
    ├── components/
    └── theme/
</code></pre>

<p>
  In <code>components</code> liegt jede Composable in eigener Datei.
  In <code>theme</code> liegen Farben, Typografie und das globale Material Theme.
</p>

<hr />

<h2>Komponenten</h2>

<h3>Basis</h3>
<ul>
  <li><code>AppNameText</code></li>
  <li><code>CircleImage</code></li>
  <li><code>ProfileBio</code></li>
  <li><code>StoryItem</code></li>
  <li><code>StoryItemRing</code></li>
</ul>

<h3>Post / Feed</h3>
<ul>
  <li><code>PostInfoRow</code></li>
  <li><code>PostItem</code></li>
  <li><code>PostList</code></li>
  <li><code>PostGrid</code></li>
</ul>

<h3>Profil / Header</h3>
<ul>
  <li><code>ProfileStats</code></li>
  <li><code>ProfileSuggestionCard</code></li>
  <li><code>HomeHeader</code></li>
</ul>

<h3>Story / Listen</h3>
<ul>
  <li><code>StoryList</code></li>
</ul>

<h3>Eigene zusätzliche Komponenten</h3>
<ul>
  <li><code>NotificationItem</code></li>
  <li><code>MessagePreviewCard</code></li>
  <li><code>CommentInputBar</code></li>
  <li><code>SearchBar</code></li>
  <li><code>LiveBadge</code></li>
</ul>

<hr />

<h2>Theme</h2>

<p>
  Das Projekt nutzt ein eigenes Material 3 Theme.
</p>

<ul>
  <li>eigene Farbpalette für hell + dunkel</li>
  <li>eigene Typografie</li>
  <li>zentrales <code>KomponentenkatalogTheme</code></li>
</ul>

<p>
  Dadurch sehen Komponenten konsistenter aus und lassen sich einfacher weiterentwickeln.
</p>

<hr />

<h2>Previews</h2>

<p>
  Für Komponenten gibt es mehrere Preview-Modi über eine gemeinsame Annotation:
</p>

<ul>
  <li>Hell</li>
  <li>Dunkel</li>
  <li>Phone</li>
</ul>

<p>
  Das hilft dabei, Komponenten schneller zu prüfen, ohne sie immer direkt im Emulator zu öffnen.
</p>

<hr />

<h2>Doku Stil</h2>

<p>
  Alle wichtigen Composables wurden zusätzlich mit KDoc dokumentiert.
</p>

<ul>
  <li><code>@param</code> für Eingaben</li>
  <li><code>@return</code> für Rückgabe</li>
</ul>

<hr />

<h2>Warum dieses Projekt hilfreich war</h2>

<p>
  Dieses Projekt war gut, um nicht nur "irgendwie UI" zu bauen,
  sondern bewusst in wiederverwendbaren Komponenten zu denken.
</p>

<p>
  Genau das macht später große Screens deutlich leichter:
  kleine Teile bauen, testen, stylen, dann zusammensetzen.
</p>

<hr />

<h2>Status</h2>

<p>
  Projekt aktuell als Component Catalog aufgebaut.
  Also noch keine vollständige Social Media App, sondern ein sauberer Baukasten für spätere Screens.
</p>
