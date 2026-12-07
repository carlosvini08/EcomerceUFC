<%@page contentType="text/html" pageEncoding="UTF-8"%>
        </main>
        <footer class="footer bg-body-tertiary">
            <div class="container bg-body-tertiary py-2 vh-100">
                <span class="text-muted fs-6">&copy; <%= java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)%> SMD e-commerce</span>
            </div>
        </footer>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.bundle.min.js" integrity="sha384-j1CDi7MgGQ12Z7Qab0qlWQ/Qqz24Gc6BM0thvEMVjHnfYGF0rmFCozFSxQBxwHKO" crossorigin="anonymous"></script>
        <script src="<%= request.getContextPath() %>/js/validation.js" type="text/javascript"></script>    
    </body>
</html>