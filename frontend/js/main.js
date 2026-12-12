
// Main entry point of the VIRASAT frontend

const h = React.createElement;

// Get the root element from index.html
const rootElement = document.getElementById("root");

// Create a React root
const root = ReactDOM.createRoot(rootElement);

// Main application component
function App() {

    return h(React.Fragment, null,

        h(window.VirasatNavbar),

        h(window.VirasatHome),

        h(window.VirasatFooter)

    );
}

// Display the application
root.render(h(App));
