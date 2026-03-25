import { useState } from "react";

const primaryNav = ["Home", "Courses", "About Us", "Pricing", "Shop"];

const navLinkBase =
  "rounded-lg px-3.5 py-2.5 font-medium text-content-secondary hover:bg-brand-hover hover:text-white transition";
const cssClassNames = {
  navLinkBase,
  navLinkActive: `${navLinkBase} bg-brand-light text-surface`,
};

export default function Header() {
  const [currentNav, setCurrentNav] = useState("Courses");

  return (
    <header className="px-4 py-1 shadow-sm">
      <div className="px-4 py-2 flex justify-between">
        <div className="flex justify-start gap-8 place-items-center">
          <a href="#" aria-label="LeanQuiz home">
            <span className="text-xl font-bold border-0 px-3 py-2 rounded-lg bg-brand text-white">
              LQ
            </span>
          </a>

          <nav aria-label="Primary">
            <ul className="m-0 flex list-none flex-wrap place-items-center gap-2 p-0 ">
              {primaryNav.map((item) => (
                <li key={item}>
                  <a
                    href="#"
                    onClick={(event) => {
                      event.preventDefault();
                      setCurrentNav(item);
                    }}
                    aria-current={currentNav === item ? "page" : undefined}
                    className={
                      currentNav === item
                        ? cssClassNames.navLinkActive
                        : cssClassNames.navLinkBase
                    }
                  >
                    {item}
                  </a>
                </li>
              ))}
            </ul>
          </nav>
        </div>

        <div className="flex justify-end gap-4 place-items-center">
          <a
            href="#"
            className="px-4 py-2 rounded-lg hover:bg-content-muted hover:text-white transition"
          >
            Sign Up
          </a>
          <button
            type="button"
            className="px-4 py-2 rounded-lg bg-brand text-white transition hover:bg-brand-hover"
          >
            Login
          </button>
        </div>
      </div>
    </header>
  );
}
