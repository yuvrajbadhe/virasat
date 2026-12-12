
/*
 * VIRASAT - Homepage
 *
 * Purpose:
 * 1. Display the homepage hero section.
 * 2. Show Maharashtra tourist destinations.
 * 3. Allow visitors to search destinations.
 * 4. Filter destinations by category.
 */

window.VirasatHome = function () {

    // React helper used to create HTML elements
    const h = React.createElement;

    // React state hooks
    const useState = React.useState;

    // Stores the text entered in the search box
    const [search, setSearch] = useState("");

    // Stores the selected destination category
    const [category, setCategory] = useState("All");


    // Initial destination information
    const destinations = [

        {
            name: "Gateway of India",
            location: "Mumbai, Maharashtra",
            category: "Historical",
            description: "An iconic monument overlooking the Arabian Sea.",
            theme: "theme-mumbai"
        },

        {
            name: "Ajanta Caves",
            location: "Chhatrapati Sambhajinagar, Maharashtra",
            category: "Heritage",
            description: "Ancient rock-cut caves famous for their beautiful paintings.",
            theme: "theme-ajanta"
        },

        {
            name: "Shaniwar Wada",
            location: "Pune, Maharashtra",
            category: "Historical",
            description: "A historic fortification associated with the Peshwas.",
            theme: "theme-pune"
        },

        {
            name: "Mahabaleshwar",
            location: "Satara, Maharashtra",
            category: "Nature",
            description: "A scenic hill station located in the Western Ghats.",
            theme: "theme-nature"
        },

        {
            name: "Ellora Caves",
            location: "Chhatrapati Sambhajinagar, Maharashtra",
            category: "Heritage",
            description: "Remarkable rock-cut caves representing India's rich heritage.",
            theme: "theme-ellora"
        },

        {
            name: "Raigad Fort",
            location: "Raigad, Maharashtra",
            category: "Historical",
            description: "A hill fort with an important place in Maratha history.",
            theme: "theme-raigad"
        }

    ];


    // Filter destinations according to search text and category
    const filteredDestinations = destinations.filter(function (destination) {

        // Check whether the search text matches the name or location
        const matchesSearch =
            destination.name.toLowerCase().includes(search.toLowerCase()) ||
            destination.location.toLowerCase().includes(search.toLowerCase());

        // Check whether the selected category matches
        const matchesCategory =
            category === "All" || destination.category === category;

        // Show a destination only when both conditions are satisfied
        return matchesSearch && matchesCategory;

    });


    // Display the homepage
    return h(
        React.Fragment,
        null,

        // ----------------------------------
        // HERO SECTION
        // ----------------------------------

        h(
            "section",
            {
                className: "hero",
                id: "home"
            },

            h(
                "span",
                { className: "hero-label" },
                "EXPLORE THE HERITAGE OF INDIA"
            ),

            h(
                "h1",
                null,
                "Discover Culture. Experience Heritage."
            ),

            h(
                "p",
                null,
                "Explore India's timeless destinations and unforgettable experiences."
            ),

            h(
                "button",
                {
                    onClick: function () {

                        // Scroll smoothly to the destinations section
                        document
                            .getElementById("destinations")
                            .scrollIntoView({ behavior: "smooth" });

                    }
                },
                "Explore Destinations"
            )

        ),


        // ----------------------------------
        // DESTINATIONS SECTION
        // ----------------------------------

        h(
            "section",
            {
                className: "destinations-section",
                id: "destinations"
            },

            // Section heading
            h(
                "div",
                { className: "section-heading" },

                h(
                    "span",
                    { className: "section-label" },
                    "EXPLORE MAHARASHTRA"
                ),

                h(
                    "h2",
                    null,
                    "Discover Amazing Destinations"
                ),

                h(
                    "p",
                    null,
                    "Find historical places, cultural treasures and natural wonders."
                )

            ),


            // Search box
            h(
                "div",
                { className: "destination-search" },

                h(
                    "input",
                    {
                        type: "text",
                        placeholder: "Search destinations or locations...",
                        value: search,

                        // Update search state whenever the visitor types
                        onChange: function (event) {
                            setSearch(event.target.value);
                        }
                    }
                )

            ),


            // Category filter buttons
            h(
                "div",
                { className: "category-filters" },

                ["All", "Historical", "Heritage", "Nature"].map(
                    function (item) {

                        return h(
                            "button",
                            {
                                key: item,

                                // Highlight the currently selected category
                                className: category === item ? "active" : "",

                                // Update category when clicked
                                onClick: function () {
                                    setCategory(item);
                                }
                            },
                            item
                        );

                    }
                )

            ),


            // Destination cards
            h(
                "div",
                { className: "destination-grid" },

                filteredDestinations.length > 0

                    // Display matching destinations
                    ? filteredDestinations.map(function (destination) {

                        return h(
                            window.VirasatDestinationCard,
                            {
                                key: destination.name,
                                name: destination.name,
                                location: destination.location,
                                category: destination.category,
                                description: destination.description,
                                theme: destination.theme
                            }
                        );

                    })

                    // Display a message when no destination matches
                    : h(
                        "p",
                        { className: "no-results" },
                        "No destinations found. Try another search."
                    )

            )

        )

    );

};
