const supportLinks = ["Help Center", "Terms", "Privacy", "Community"];

export default function Footer() {
  return (
    <footer className="bg-slate-900 px-0 pb-5 pt-11 text-slate-200">
      <div className="container grid grid-cols-1 gap-5 md:grid-cols-[1.3fr_1fr_1fr]">
        <div>
          <h3 className="mb-3 mt-0 text-xl font-semibold text-white">
            LeanQuiz Academy
          </h3>
          <p className="text-slate-300">
            Build better digital products with guided training in design,
            product thinking, and collaborative workflows.
          </p>
        </div>
        <div>
          <h4 className="mb-3 mt-0 text-base font-semibold text-white">
            Support
          </h4>
          <ul className="m-0 grid list-none gap-2 p-0">
            {supportLinks.map((link) => (
              <li key={link}>
                <a href="#" className="text-slate-300 hover:text-white">
                  {link}
                </a>
              </li>
            ))}
          </ul>
        </div>
        <div>
          <h4 className="mb-3 mt-0 text-base font-semibold text-white">
            Contact
          </h4>
          <p className="text-slate-300">hello@leanquiz.dev</p>
          <p className="text-slate-300">Mon-Fri, 9:00-18:00</p>
        </div>
      </div>
      <p className="mt-7 text-center text-[13px] text-slate-400">
        © 2026 LeanQuiz. All rights reserved.
      </p>
    </footer>
  );
}
