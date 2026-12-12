
/*
 * VIRASAT - Destination Card Component
 *
 * Purpose:
 * Displays information about an individual tourist destination.
 * This component is reusable for multiple destinations.
 */

window.VirasatDestinationCard = function (props) {

    // React helper for creating HTML elements
    const h = React.createElement;

    // Return the destination card
    return h(
        "article",
        { className: "destination-card" },

        // Destination image area
        h(
            "div",
            {
                className: "destination-image " + props.theme
            },

            // Destination category label
            h(
                "span",
                { className: "destination-category" },
                props.category
            )
        ),

        // Destination information area
        h(
            "div",
            { className: "destination-info" },

            // Destination name
            h("h3", null, props.name),

            // Destination location
            h("p", null, props.location),

            // Destination description
            h(
                "p",
                { className: "destination-description" },
                props.description
            ),

            // Explore destination button
            h(
                "button",
                {
                    className: "destination-button",

                    onClick: function () {
                        alert(
                            "More information about " +
                            props.name +
                            " will be available soon!"
                        );
                    }
                },
                "Explore Destination"
            )
        )
    );
};
