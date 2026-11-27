import { useEffect, useState } from "react";

function App() {
    const [books, setBooks] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        // Fetch books from the backend API
        fetch("http://localhost:8080/api/findall")
            .then(response => {
                if (!response.ok) {
                    throw new Error("Failed to fetch books");
                }
                return response.json();
            })
            .then(data => {
                setBooks(data);
                setLoading(false);
            })
            .catch(err => {
                setError(err.message);
                setLoading(false);
            });
    }, []);

    if (loading) return <p>Loading books...</p>;
    if (error) return <p>Error: {error}</p>;

    return (
        <div style={{ padding: "20px" }}>
            <h1>Book List</h1>
            <table border="1" cellPadding="10" style={{ borderCollapse: "collapse", width: "100%"}}>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Author</th>
                        <th>Title</th>
                        <th>Genre</th>
                        <th>Price</th>
                        <th>Publish Date</th>
                        <th>Description</th>
                    </tr>
                </thead>
                <tbody>
                    {books.map(book => (
                        <tr key={book.id}>
                            <td>{book.id}</td>
                            <td>{book.author}</td>
                            <td>{book.title}</td>
                            <td>{book.genre}</td>
                            <td>{book.price}</td>
                            <td>{book.publish_date}</td>
                            <td>{book.description}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}
export default App;