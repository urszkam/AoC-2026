.PHONY: clean FORCE

clean:
	find . -type d -name .mypy_cache -prune -exec rm -rf {} +

day%: day%/main.py FORCE
	python3 $<

FORCE:
