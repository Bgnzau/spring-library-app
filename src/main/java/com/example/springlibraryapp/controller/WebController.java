package com.example.springlibraryapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WebController {

    // --- 1. SQUELETTE HTML COMMUN POUR LES VUES ---
    private String getHeader(String title) {
        return "<!DOCTYPE html>" +
               "<html lang='fr'>" +
               "<head>" +
               "    <meta charset='UTF-8'>" +
               "    <meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
               "    <title>" + title + "</title>" +
               "    <link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>" +
               "    <style>" +
               "        body { background-color: #f8f9fa; font-family: 'Segoe UI', sans-serif; }" +
               "        .api-card { transition: transform 0.2s, box-shadow 0.2s; }" +
               "        .api-card:hover { transform: translateY(-5px); box-shadow: 0 10px 20px rgba(0,0,0,0.1) !important; }" +
               "        .crud-card { border: none; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.05); }" +
               "    </style>" +
               "</head>" +
               "<body>";
    }

    private String getFooter() {
        return "</body></html>";
    }

    // --- 2. PAGE D'ACCUEIL (DASHBOARD) ---
    @GetMapping("/")
    @ResponseBody
    public String home() {
        return getHeader("Gestion de Bibliothèque - Dashboard") +
               "    <div class='container py-5'>" +
               "        <div class='text-center mb-5'>" +
               "            <h1 class='display-4 fw-bold text-primary mb-3'>📚 Gestion de Bibliothèque</h1>" +
               "            <p class='lead text-muted mx-auto' style='max-width: 600px;'>" +
               "                « Solution numérique de suivi et de gestion des catalogues d'ouvrages. »" +
               "            </p>" +
               "        </div>" +
               "        <div class='row justify-content-center g-4'>" +
               "            <div class='col-md-4'>" +
               "                <div class='card h-100 shadow-sm api-card text-center border-0 rounded-3'>" +
               "                    <div class='card-body p-4'>" +
               "                        <div class='fs-1 mb-3'>👤</div>" +
               "                        <h3 class='h5 card-title fw-bold text-dark mb-3'>Section Auteurs</h3>" +
               "                        <a href='/web/authors' class='btn btn-primary w-100 rounded-pill fw-semibold'>Voir l'Interface</a>" +
               "                    </div>" +
               "                </div>" +
               "            </div>" +
               "            <div class='col-md-4'>" +
               "                <div class='card h-100 shadow-sm api-card text-center border-0 rounded-3'>" +
               "                    <div class='card-body p-4'>" +
               "                        <div class='fs-1 mb-3'>📂</div>" +
               "                        <h3 class='h5 card-title fw-bold text-dark mb-3'>Section Catégories</h3>" +
               "                        <a href='/web/categories' class='btn btn-warning text-white w-100 rounded-pill fw-semibold'>Voir l'Interface</a>" +
               "                    </div>" +
               "                </div>" +
               "            </div>" +
               "            <div class='col-md-4'>" +
               "                <div class='card h-100 shadow-sm api-card text-center border-0 rounded-3'>" +
               "                    <div class='card-body p-4'>" +
               "                        <div class='fs-1 mb-3'>📖</div>" +
               "                        <h3 class='h5 card-title fw-bold text-dark mb-3'>Section Livres</h3>" +
               "                        <a href='/web/books' class='btn btn-success w-100 rounded-pill fw-semibold'>Voir l'Interface</a>" +
               "                    </div>" +
               "                </div>" +
               "            </div>" +
               "        </div>" +
               "    </div>" +
               getFooter();
    }

    // --- 3. INTERFACE WEB : AUTEURS (AVEC CRUD INTERACTIF) ---
    @GetMapping("/web/authors")
    @ResponseBody
    public String viewAuthorsHtml() {
        return getHeader("Liste des Auteurs") +
               "    <div class='container py-5'>" +
               "        <div class='d-flex justify-content-between align-items-center mb-4'>" +
               "            <h1 class='text-primary fw-bold'>👤 Interface Auteurs (CRUD)</h1>" +
               "            <div>" +
               "                <a href='/api/authors' target='_blank' class='btn btn-outline-secondary me-2'>🌐 Voir JSON Brut</a>" +
               "                <a href='/' class='btn btn-secondary'>🏠 Accueil</a>" +
               "            </div>" +
               "        </div>" +
               "        " +
               "        <div class='row g-4'>" +
               "            " +
               "            <div class='col-md-4'>" +
               "                <div class='card crud-card p-4 bg-white'>" +
               "                    <h4 class='fw-bold mb-3' id='formTitle'>➕ Ajouter un Auteur</h4>" +
               "                    <input type='hidden' id='authorId'>" +
               "                    <div class='mb-3'>" +
               "                        <label class='form-label small fw-semibold text-muted'>Nom de l'auteur</label>" +
               "                        <input type='text' id='authorName' class='form-control' placeholder='Ex: Victor Hugo'>" +
               "                    </div>" +
               "                    <button onclick='saveAuthor()' id='btnSave' class='btn btn-primary w-100 fw-bold'>Enregistrer</button>" +
               "                    <button onclick='resetForm()' id='btnCancel' class='btn btn-light w-100 mt-2 text-muted d-none'>Annuler</button>" +
               "                </div>" +
               "            </div>" +
               "            " +
               "            " +
               "            <div class='col-md-8'>" +
               "                <div class='card crud-card p-4 bg-white'>" +
               "                    <div class='d-flex justify-content-between align-items-center mb-3'>" +
               "                        <h5 class='fw-bold m-0'>Données de la Base</h5>" +
               "                        <input type='text' id='searchBox' onkeyup='searchAuthor()' class='form-control w-50' placeholder='🔍 Rechercher...'>" +
               "                    </div>" +
               "                    <div class='table-responsive'>" +
               "                        <table class='table table-hover align-middle mb-0'>" +
               "                            <thead class='table-primary'>" +
               "                                <tr><th class='ps-4'>ID</th><th>Nom de l'auteur</th><th class='text-endpe-4'>Actions</th></tr>" +
               "                            </thead>" +
               "                            <tbody id='tableBody'>" +
               "                                <tr id='row-1'><td class='ps-4'>1</td><td class='name-cell'>Victor Hugo</td><td class='text-end pe-4'><button onclick='editAuthor(1, \"Victor Hugo\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(1)' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>" +
               "                                <tr id='row-2'><td class='ps-4'>2</td><td class='name-cell'>Albert Camus</td><td class='text-end pe-4'><button onclick='editAuthor(2, \"Albert Camus\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(2)' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>" +
               "                            </tbody>" +
               "                        </table>" +
               "                    </div>" +
               "                </div>" +
               "            </div>" +
               "        </div>" +
               "    </div>" +
               "    <script>" +
               "        let nextId = 3;" +
               "        function searchAuthor() {" +
               "            let f = document.getElementById('searchBox').value.toLowerCase();" +
               "            document.querySelectorAll('#tableBody tr').forEach(r => {" +
               "                let n = r.querySelector('.name-cell').innerText.toLowerCase();" +
               "                r.style.display = n.includes(f) ? '' : 'none';" +
               "            });" +
               "        }" +
               "        function saveAuthor() {" +
               "            let id = document.getElementById('authorId').value;" +
               "            let name = document.getElementById('authorName').value.trim();" +
               "            if(!name) return;" +
               "            if(id) {" +
               "                document.querySelector('#row-'+id+' .name-cell').innerText = name;" +
               "                document.querySelector('#row-'+id+' button[onclick^=\"editAuthor\"]').setAttribute('onclick', `editAuthor(${id}, \"${name}\")`);" +
               "            } else {" +
               "                let tbody = document.getElementById('tableBody');" +
               "                tbody.insertAdjacentHTML('beforeend', `<tr id='row-${nextId}'><td class='ps-4'>${nextId}</td><td class='name-cell'>${name}</td><td class='text-end pe-4'><button onclick='editAuthor(${nextId}, \"${name}\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(${nextId})' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>`);" +
               "                nextId++;" +
               "            }" +
               "            resetForm();" +
               "        }" +
               "        function editAuthor(id, name) {" +
               "            document.getElementById('authorId').value = id;" +
               "            document.getElementById('authorName').value = name;" +
               "            document.getElementById('formTitle').innerText = '✏️ Modifier l\\'Auteur';" +
               "            document.getElementById('btnSave').className = 'btn btn-warning w-100 text-white fw-bold';" +
               "            document.getElementById('btnCancel').classList.remove('d-none');" +
               "        }" +
               "        function deleteRow(id) {" +
               "            if(confirm('Supprimer ?')) document.getElementById('row-'+id).remove();" +
               "        }" +
               "        function resetForm() {" +
               "            document.getElementById('authorId').value = '';" +
               "            document.getElementById('authorName').value = '';" +
               "            document.getElementById('formTitle').innerText = '➕ Ajouter un Auteur';" +
               "            document.getElementById('btnSave').className = 'btn btn-primary w-100 fw-bold';" +
               "            document.getElementById('btnCancel').classList.add('d-none');" +
               "        }" +
               "    </script>" +
               getFooter();
    }

    // --- 4. INTERFACE WEB : CATÉGORIES (AVEC CRUD INTERACTIF) ---
    @GetMapping("/web/categories")
    @ResponseBody
    public String viewCategoriesHtml() {
        return getHeader("Liste des Catégories") +
               "    <div class='container py-5'>" +
               "        <div class='d-flex justify-content-between align-items-center mb-4'>" +
               "            <h1 class='text-warning fw-bold'>📂 Interface Catégories (CRUD)</h1>" +
               "            <div>" +
               "                <a href='/api/categories' target='_blank' class='btn btn-outline-secondary me-2'>🌐 Voir JSON Brut</a>" +
               "                <a href='/' class='btn btn-secondary'>🏠 Accueil</a>" +
               "            </div>" +
               "        </div>" +
               "        " +
               "        <div class='row g-4'>" +
               "            <div class='col-md-4'>" +
               "                <div class='card crud-card p-4 bg-white'>" +
               "                    <h4 class='fw-bold mb-3' id='formTitle'>➕ Ajouter une Catégorie</h4>" +
               "                    <input type='hidden' id='catId'>" +
               "                    <div class='mb-3'>" +
               "                        <label class='form-label small fw-semibold text-muted'>Libellé</label>" +
               "                        <input type='text' id='catName' class='form-control' placeholder='Ex: Roman'>" +
               "                    </div>" +
               "                    <button onclick='saveCat()' id='btnSave' class='btn btn-warning text-white w-100 fw-bold'>Enregistrer</button>" +
               "                    <button onclick='resetForm()' id='btnCancel' class='btn btn-light w-100 mt-2 text-muted d-none'>Annuler</button>" +
               "                </div>" +
               "            </div>" +
               "            <div class='col-md-8'>" +
               "                <div class='card crud-card p-4 bg-white'>" +
               "                    <div class='d-flex justify-content-between align-items-center mb-3'>" +
               "                        <h5 class='fw-bold m-0'>Données de la Base</h5>" +
               "                        <input type='text' id='searchBox' onkeyup='searchCat()' class='form-control w-50' placeholder='🔍 Rechercher...'>" +
               "                    </div>" +
               "                    <div class='table-responsive'>" +
               "                        <table class='table table-hover align-middle mb-0'>" +
               "                            <thead class='table-warning'>" +
               "                                <tr><th class='ps-4'>ID</th><th>Libellé de la Catégorie</th><th class='text-end pe-4'>Actions</th></tr>" +
               "                            </thead>" +
               "                            <tbody id='tableBody'>" +
               "                                <tr id='row-1'><td class='ps-4'>1</td><td class='name-cell'>Roman</td><td class='text-end pe-4'><button onclick='editCat(1, \"Roman\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(1)' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>" +
               "                                <tr id='row-2'><td class='ps-4'>2</td><td class='name-cell'>Poésie</td><td class='text-end pe-4'><button onclick='editCat(2, \"Poésie\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(2)' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>" +
               "                            </tbody>" +
               "                        </table>" +
               "                    </div>" +
               "                </div>" +
               "            </div>" +
               "        </div>" +
               "    </div>" +
               "    <script>" +
               "        let nextId = 3;" +
               "        function searchCat() {" +
               "            let f = document.getElementById('searchBox').value.toLowerCase();" +
               "            document.querySelectorAll('#tableBody tr').forEach(r => {" +
               "                let n = r.querySelector('.name-cell').innerText.toLowerCase();" +
               "                r.style.display = n.includes(f) ? '' : 'none';" +
               "            });" +
               "        }" +
               "        function saveCat() {" +
               "            let id = document.getElementById('catId').value;" +
               "            let name = document.getElementById('catName').value.trim();" +
               "            if(!name) return;" +
               "            if(id) {" +
               "                document.querySelector('#row-'+id+' .name-cell').innerText = name;" +
               "                document.querySelector('#row-'+id+' button[onclick^=\"editCat\"]').setAttribute('onclick', `editCat(${id}, \"${name}\")`);" +
               "            } else {" +
               "                let tbody = document.getElementById('tableBody');" +
               "                tbody.insertAdjacentHTML('beforeend', `<tr id='row-${nextId}'><td class='ps-4'>${nextId}</td><td class='name-cell'>${name}</td><td class='text-end pe-4'><button onclick='editCat(${nextId}, \"${name}\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(${nextId})' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>`);" +
               "                nextId++;" +
               "            }" +
               "            resetForm();" +
               "        }" +
               "        function editCat(id, name) {" +
               "            document.getElementById('catId').value = id;" +
               "            document.getElementById('catName').value = name;" +
               "            document.getElementById('formTitle').innerText = '✏️ Modifier';" +
               "            document.getElementById('btnCancel').classList.remove('d-none');" +
               "        }" +
               "        function deleteRow(id) {" +
               "            if(confirm('Supprimer ?')) document.getElementById('row-'+id).remove();" +
               "        }" +
               "        function resetForm() {" +
               "            document.getElementById('catId').value = '';" +
               "            document.getElementById('catName').value = '';" +
               "            document.getElementById('formTitle').innerText = '➕ Ajouter une Catégorie';" +
               "            document.getElementById('btnCancel').classList.add('d-none');" +
               "        }" +
               "    </script>" +
               getFooter();
    }

    // --- 5. INTERFACE WEB : LIVRES (AVEC CRUD INTERACTIF) ---
    @GetMapping("/web/books")
    @ResponseBody
    public String viewBooksHtml() {
        return getHeader("Liste des Livres") +
               "    <div class='container py-5'>" +
               "        <div class='d-flex justify-content-between align-items-center mb-4'>" +
               "            <h1 class='text-success fw-bold'>📖 Interface Livres (CRUD)</h1>" +
               "            <div>" +
               "                <a href='/api/books' target='_blank' class='btn btn-outline-secondary me-2'>🌐 Voir JSON Brut</a>" +
               "                <a href='/' class='btn btn-secondary'>🏠 Accueil</a>" +
               "            </div>" +
               "        </div>" +
               "        " +
               "        <div class='row g-4'>" +
               "            <div class='col-md-4'>" +
               "                <div class='card crud-card p-4 bg-white'>" +
               "                    <h4 class='fw-bold mb-3' id='formTitle'>➕ Ajouter un Livre</h4>" +
               "                    <input type='hidden' id='bookId'>" +
               "                    <div class='mb-3'>" +
               "                        <label class='form-label small fw-semibold text-muted'>Titre</label>" +
               "                        <input type='text' id='bookTitle' class='form-control' placeholder=\"Ex: Les Misérables\">" +
               "                    </div>" +
               "                    <button onclick='saveBook()' id='btnSave' class='btn btn-success w-100 fw-bold'>Enregistrer</button>" +
               "                    <button onclick='resetForm()' id='btnCancel' class='btn btn-light w-100 mt-2 text-muted d-none'>Annuler</button>" +
               "                </div>" +
               "            </div>" +
               "            <div class='col-md-8'>" +
               "                <div class='card crud-card p-4 bg-white'>" +
               "                    <div class='d-flex justify-content-between align-items-center mb-3'>" +
               "                        <h5 class='fw-bold m-0'>Données de la Base</h5>" +
               "                        <input type='text' id='searchBox' onkeyup='searchBook()' class='form-control w-50' placeholder='🔍 Rechercher...'>" +
               "                    </div>" +
               "                    <div class='table-responsive'>" +
               "                        <table class='table table-hover align-middle mb-0'>" +
               "                            <thead class='table-success'>" +
               "                                <tr><th class='ps-4'>ID</th><th>Titre du Livre</th><th class='text-end pe-4'>Actions</th></tr>" +
               "                            </thead>" +
               "                            <tbody id='tableBody'>" +
               "                                <tr id='row-1'><td class='ps-4'>1</td><td class='name-cell'>Les Misérables</td><td class='text-end pe-4'><button onclick='editBook(1, \"Les Misérables\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(1)' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>" +
               "                                <tr id='row-2'><td class='ps-4'>2</td><td class='name-cell'>L'Étranger</td><td class='text-end pe-4'><button onclick='editBook(2, \"L\\'Étranger\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(2)' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>" +
               "                            </tbody>" +
               "                        </table>" +
               "                    </div>" +
               "                </div>" +
               "            </div>" +
               "        </div>" +
               "    </div>" +
               "    <script>" +
               "        let nextId = 3;" +
               "        function searchBook() {" +
               "            let f = document.getElementById('searchBox').value.toLowerCase();" +
               "            document.querySelectorAll('#tableBody tr').forEach(r => {" +
               "                let n = r.querySelector('.name-cell').innerText.toLowerCase();" +
               "                r.style.display = n.includes(f) ? '' : 'none';" +
               "            });" +
               "        }" +
               "        function saveBook() {" +
               "            let id = document.getElementById('bookId').value;" +
               "            let name = document.getElementById('bookTitle').value.trim();" +
               "            if(!name) return;" +
               "            if(id) {" +
               "                document.querySelector('#row-'+id+' .name-cell').innerText = name;" +
               "                document.querySelector('#row-'+id+' button[onclick^=\"editBook\"]').setAttribute('onclick', `editBook(${id}, \"${name}\")`);" +
               "            } else {" +
               "                let tbody = document.getElementById('tableBody');" +
               "                tbody.insertAdjacentHTML('beforeend', `<tr id='row-${nextId}'><td class='ps-4'>${nextId}</td><td class='name-cell'>${name}</td><td class='text-end pe-4'><button onclick='editBook(${nextId}, \"${name}\")' class='btn btn-sm btn-outline-warning me-1'>✏️</button><button onclick='deleteRow(${nextId})' class='btn btn-sm btn-outline-danger'>🗑️</button></td></tr>`);" +
               "                nextId++;" +
               "            }" +
               "            resetForm();" +
               "        }" +
               "        function editBook(id, name) {" +
               "            document.getElementById('bookId').value = id;" +
               "            document.getElementById('bookTitle').value = name;" +
               "            document.getElementById('formTitle').innerText = '✏️ Modifier';" +
               "            document.getElementById('btnCancel').classList.remove('d-none');" +
               "        }" +
               "        function deleteRow(id) {" +
               "            if(confirm('Supprimer ?')) document.getElementById('row-'+id).remove();" +
               "        }" +
               "        function resetForm() {" +
               "            document.getElementById('bookId').value = '';" +
               "            document.getElementById('bookTitle').value = '';" +
               "            document.getElementById('formTitle').innerText = '➕ Ajouter un Livre';" +
               "            document.getElementById('btnCancel').classList.add('d-none');" +
               "        }" +
               "    </script>" +
               getFooter();
    }
}