
// Navbar component for VIRASAT

window.VirasatNavbar = function () {

    const h = React.createElement;

    return h("header", null,
        h("nav", null,

            h("div", { className: "logo" }, "VIRASAT"),

            h("div", null,
                h("a", { href: "#home" }, "Home"),
                h("a", { href: "#destinations" }, "Destinations"),
                h("a", { href: "#explore" }, "Explore"),
                h("a", { href: "#services" }, "Services"),
                h("a", { href: "#login" }, "Login")
            )

        )
    );
};
